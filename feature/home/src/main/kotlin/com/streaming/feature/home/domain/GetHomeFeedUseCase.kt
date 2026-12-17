package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppError
import com.streaming.core.common.result.AppResult
import com.streaming.core.network.newtv.NewTvClient
import com.streaming.core.network.newtv.NewTvMainFeed
import com.streaming.core.network.newtv.NewTvPost
import com.streaming.core.network.newtv.NewTvSession
import com.streaming.feature.home.presentation.HomeFeed
import com.streaming.feature.home.presentation.HomeItem
import com.streaming.feature.home.presentation.HomeProvider
import com.streaming.feature.home.presentation.HomeSection
import com.streaming.feature.home.presentation.HomeSectionLayout
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import java.util.concurrent.ConcurrentHashMap

class GetHomeFeedUseCase(
    private val client: NewTvClient = NewTvClient()
) {
    private val cache = ConcurrentHashMap<String, NewTvPost>()

    private val providers = listOf(
        HomeProvider("nf", "Netflix", "https://tv.imgcdn.kim/newtv/img/nf.webp"),
        HomeProvider("pv", "Prime Video", "https://tv.imgcdn.kim/newtv/img/pv.webp"),
        HomeProvider("hs", "Disney+ Hotstar", "https://tv.imgcdn.kim/newtv/img/hs.jpg")
    )

    private val indianRegex = Regex(
        "indian|bollywood|tamil|telugu|hindi|malayalam|punjabi|kannada|marathi|bengali|desi",
        RegexOption.IGNORE_CASE
    )

    private val boosts = mapOf(
        "nf" to listOf(
            "Top 10 Series in Netflix Today", "Top 10 Movies in Netflix Today", "K-Dramas",
            "Anime", "New on Netflix", "Only on Netflix", "Horror Movies",
            "Workplace TV Shows", "Adrenaline Rush Action & Adventure", "Crime TV Shows"
        ),
        "pv" to listOf(
            "Top 10 Series in Prime", "Top 10 Movies in Prime", "Anime TV",
            "Crunchyroll: Most Popular", "Action And Adventure Movies", "Horror Films",
            "Featured Originals: Series", "Featured Originals: Movies"
        ),
        "hs" to listOf(
            "Korean", "MCU Complete Timeline", "MCU Movie Timeline",
            "Marvel Live Action Series and Specials", "Walt Disney Animation Studios",
            "Pixar Through The Years", "Movies", "Series", "Horror stories", "Comedy Movies"
        )
    )

    suspend operator fun invoke(
        providerId: String = "nf",
        tabId: String = "all"
    ): AppResult<HomeFeed> {
        val ott = providerId.takeIf { it in setOf("nf", "pv", "hs") } ?: "nf"
        val token = ensureToken() ?: return AppResult.Error(AppError.Unauthorized("Gagal mendapatkan sesi OTP dari server"))
        val serverPage = if (ott == "hs") "all" else when (tabId) {
            "show" -> "show"
            "movie" -> "movie"
            else -> "all"
        }
        var feed = client.fetchMain(ott, serverPage, token)
        if (feed == null || feed.status == "otp") {
            val fresh = client.requestOtp(DEFAULT_OTP)
            val newToken = fresh.token
            if (fresh.ok && newToken != null) {
                NewTvSession.token = newToken
                feed = client.fetchMain(ott, serverPage, newToken)
            }
        }
        if (feed == null) return AppResult.Error(AppError.Network("Tidak dapat terhubung ke server"))
        if (feed.status != "ok") return AppResult.Error(AppError.Unknown("Server mengembalikan status: ${feed.status}"))
        val activeToken = NewTvSession.token ?: token

        val sliders = feed.sliders.take(4)
        val hero = sliders.map { slider ->
            val post = loadPost(client, ott, activeToken, slider.id)
            HomeItem(
                id = slider.id,
                title = post?.title?.takeIf { it.isNotBlank() } ?: slider.title.ifBlank { "Judul ${slider.id}" },
                subtitle = post?.let { "${it.year} · ${it.runtime}".trim(' ', '·') }.orEmpty(),
                badge = slider.ua.ifBlank { post?.ua ?: "" }.takeIf { it.isNotBlank() },
                imageUrl = slider.image.ifBlank { client.posterUrl(post?.posterTemplate ?: feed.imgCdnH, slider.id) },
                year = post?.year.orEmpty(),
                overview = slider.desc.ifBlank { post?.desc.orEmpty() },
                genres = post?.genres.orEmpty()
            )
        }

        val orderedShelves = feed.shelves
            .filterNot { indianRegex.containsMatchIn(it.category) }
            .sortedBy { shelf ->
                val idx = boosts[ott].orEmpty().indexOfFirst { it.equals(shelf.category, ignoreCase = true) }
                if (idx >= 0) idx else 100
            }
            .filter { shelf ->
                shelf.category !in boosts[ott].orEmpty() ||
                    boosts[ott].orEmpty().indexOfFirst { it.equals(shelf.category, ignoreCase = true) } in 0..40
            }
            .take(7)

        val semaphore = Semaphore(12)
        val sections = coroutineScope {
            orderedShelves.map { shelf ->
                async {
                    val items = shelf.ids.take(12).map { id ->
                        async {
                            semaphore.withPermit {
                                val post = loadPost(client, ott, activeToken, id)
                                post?.takeIf { it.status == "ok" && it.title.isNotBlank() }?.let { p ->
                                    HomeItem(
                                        id = p.mainId.ifBlank { id },
                                        title = p.title,
                                        subtitle = listOf(p.year, p.runtime).filter { it.isNotBlank() }.joinToString(" · "),
                                        badge = if (p.isSeries) "Serial" else "Film",
                                        imageUrl = client.posterUrl(p.posterTemplate.ifBlank { feed.imgCdnH }, id),
                                        year = p.year,
                                        genres = p.genres,
                                        overview = p.desc,
                                        rating = p.ua
                                    )
                                }
                            }
                        }
                    }.awaitAll().filterNotNull()
                    HomeSection(
                        title = shelf.category,
                        items = if (ott == "hs" && tabId != "all") {
                            items.filter { if (tabId == "show") it.badge == "Serial" else it.badge == "Film" }
                        } else items,
                        layout = HomeSectionLayout.POSTER
                    )
                }
            }.awaitAll().filter { it.items.isNotEmpty() }
        }

        val sectionsByTab = mapOf(tabId to sections)
        return AppResult.Success(
            HomeFeed(
                providers = providers,
                sectionsByTab = sectionsByTab,
                heroItems = hero
            )
        )
    }

    private suspend fun loadPost(
        client: NewTvClient,
        ott: String,
        token: String,
        id: String
    ): NewTvPost? {
        val key = "$ott:$id"
        cache[key]?.let { return it }
        val post = client.fetchPost(id, ott, token)
        if (post != null && post.status == "ok") {
            cache[key] = post
        }
        return post
    }

    private suspend fun ensureToken(): String? {
        NewTvSession.token?.takeIf { it.isNotBlank() }?.let { return it }
        val otp = client.requestOtp(DEFAULT_OTP)
        if (otp.ok && otp.token != null) {
            NewTvSession.token = otp.token
            return otp.token
        }
        return null
    }

    companion object {
        const val DEFAULT_OTP = "111111"
    }
}
