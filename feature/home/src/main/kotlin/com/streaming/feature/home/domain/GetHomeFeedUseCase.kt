package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppResult
import com.streaming.core.common.sample.SampleCatalog
import com.streaming.core.common.sample.SampleContentItem
import com.streaming.feature.home.presentation.HomeFeed
import com.streaming.feature.home.presentation.HomeItem
import com.streaming.feature.home.presentation.HomeProvider
import com.streaming.feature.home.presentation.HomeSection
import com.streaming.feature.home.presentation.HomeSectionLayout

class GetHomeFeedUseCase {
    suspend operator fun invoke(): AppResult<HomeFeed> {
        val providers = listOf(
            HomeProvider("nf", "Netflix", "https://tv.imgcdn.kim/newtv/img/nf.webp"),
            HomeProvider("pv", "Prime Video", "https://tv.imgcdn.kim/newtv/img/pv.webp"),
            HomeProvider("hs", "Disney+ Hotstar", "https://tv.imgcdn.kim/newtv/img/hs.jpg")
        )
        val hero = listOf(
            item("movie-dune-part-two"),
            item("series-the-last-of-us"),
            item("movie-avengers-doomsday"),
            item("series-squid-game")
        )
        val sectionsByTab = mapOf(
            "all" to listOf(
                poster(
                    "Trending Saat Ini",
                    listOf(
                        "movie-dune-part-two", "series-the-last-of-us", "movie-avengers-doomsday",
                        "series-squid-game", "series-wednesday", "series-stranger-things",
                        "series-the-boys", "movie-spirited-away", "series-severance", "series-arcane-league-of-legends"
                    )
                ),
                continueWatching(
                    listOf(
                        watch("movie-dune-part-two", 0.62f, "1j 3m tersisa"),
                        watch("series-the-last-of-us", 0.35f, "E3 · 28m tersisa"),
                        watch("series-stranger-things", 0.78f, "S4 E7 · 12m tersisa"),
                        watch("movie-dune", 0.24f, "56m tersisa"),
                        watch("series-wednesday", 0.48f, "E5 · 22m tersisa"),
                        watch("series-squid-game", 0.86f, "E6 · 8m tersisa")
                    )
                ),
                poster(
                    "Rilis Baru",
                    listOf(
                        "movie-avengers-doomsday", "movie-dune-bagian-tiga",
                        "movie-the-hunger-games-sunrise-on-the-reaping", "movie-wildwood",
                        "movie-i-play-rocky", "movie-how-to-rob-a-bank", "movie-paper-tiger",
                        "movie-you-can-see-everything", "movie-batman-knightfall-part-2-knightquest",
                        "movie-ramayana-rise-of-a-legend"
                    )
                ),
                poster(
                    "Rekomendasi Untukmu",
                    listOf(
                        "series-breaking-bad", "series-arcane-league-of-legends", "series-the-bear",
                        "series-sh-gun", "series-fallout", "series-dark", "series-better-call-saul",
                        "series-the-crown"
                    )
                ),
                poster(
                    "Film Populer",
                    listOf(
                        "movie-dune-part-two", "movie-dune", "movie-godzilla-minus-zero",
                        "movie-spirited-away", "movie-avengers-doomsday", "movie-paper-tiger",
                        "movie-la-bola-negra", "movie-inherit"
                    )
                ),
                poster(
                    "Serial Teratas",
                    listOf(
                        "series-breaking-bad", "series-game-of-thrones", "series-chernobyl",
                        "series-the-last-of-us", "series-severance", "series-the-boys",
                        "series-stranger-things", "series-the-witcher"
                    )
                ),
                poster(
                    "K-Drama Pilihan",
                    listOf(
                        "series-squid-game", "series-crash-landing-on-you", "series-vincenzo",
                        "series-kingdom", "series-sweet-home", "series-business-proposal",
                        "series-the-glory", "series-my-name"
                    )
                ),
                poster(
                    "Anime Populer",
                    listOf(
                        "series-attack-on-titan", "series-solo-leveling", "series-jujutsu-kaisen",
                        "series-naruto", "series-one-piece"
                    )
                ),
                poster(
                    "Sci-Fi & Fantasi",
                    listOf(
                        "movie-dune", "series-arcane-league-of-legends", "series-dark",
                        "series-fallout", "series-the-mandalorian", "series-loki",
                        "series-house-of-the-dragon", "series-the-witcher"
                    )
                )
            ),
            "show" to listOf(
                poster(
                    "Trending Serial",
                    listOf(
                        "series-the-last-of-us", "series-squid-game", "series-wednesday",
                        "series-stranger-things", "series-the-boys", "series-severance",
                        "series-the-bear", "series-sh-gun", "series-arcane-league-of-legends", "series-fallout"
                    )
                ),
                continueWatching(
                    listOf(
                        watch("series-the-last-of-us", 0.35f, "E3 · 28m tersisa"),
                        watch("series-stranger-things", 0.78f, "S4 E7 · 12m tersisa"),
                        watch("series-wednesday", 0.48f, "E5 · 22m tersisa"),
                        watch("series-squid-game", 0.86f, "E6 · 8m tersisa")
                    )
                ),
                poster(
                    "Episode Baru",
                    listOf(
                        "series-the-bear", "series-fallout", "series-sh-gun", "series-severance",
                        "series-the-last-of-us", "series-house-of-the-dragon", "series-solo-leveling",
                        "series-jujutsu-kaisen"
                    )
                ),
                poster(
                    "Serial Teratas",
                    listOf(
                        "series-breaking-bad", "series-game-of-thrones", "series-chernobyl",
                        "series-the-last-of-us", "series-severance", "series-the-boys",
                        "series-stranger-things", "series-the-witcher"
                    )
                ),
                poster(
                    "K-Drama",
                    listOf(
                        "series-squid-game", "series-crash-landing-on-you", "series-vincenzo",
                        "series-kingdom", "series-sweet-home", "series-business-proposal",
                        "series-itaewon-class", "series-the-glory"
                    )
                ),
                poster(
                    "Anime",
                    listOf(
                        "series-attack-on-titan", "series-solo-leveling", "series-jujutsu-kaisen",
                        "series-naruto", "series-one-piece"
                    )
                ),
                poster(
                    "Sci-Fi & Fantasi",
                    listOf(
                        "series-arcane-league-of-legends", "series-dark", "series-fallout",
                        "series-the-mandalorian", "series-loki", "series-house-of-the-dragon",
                        "series-the-witcher", "series-sweet-home"
                    )
                ),
                poster(
                    "Kriminal & Thriller",
                    listOf(
                        "series-breaking-bad", "series-better-call-saul", "series-peaky-blinders",
                        "series-the-walking-dead", "series-signal", "series-my-name",
                        "series-the-glory", "series-alice-in-borderland"
                    )
                ),
                poster(
                    "Komedi Ringan",
                    listOf(
                        "series-friends", "series-the-office", "series-brooklyn-nine-nine",
                        "series-the-bear"
                    )
                )
            ),
            "movie" to listOf(
                poster(
                    "Trending Film",
                    listOf(
                        "movie-dune-part-two", "movie-avengers-doomsday", "movie-dune-bagian-tiga",
                        "movie-spirited-away", "movie-godzilla-minus-zero", "movie-paper-tiger",
                        "movie-the-hunger-games-sunrise-on-the-reaping", "movie-inherit",
                        "movie-wildwood", "movie-la-bola-negra"
                    )
                ),
                continueWatching(
                    listOf(
                        watch("movie-dune-part-two", 0.62f, "1j 3m tersisa"),
                        watch("movie-dune", 0.24f, "56m tersisa"),
                        watch("movie-spirited-away", 0.45f, "1j 8m tersisa"),
                        watch("movie-avengers-doomsday", 0.30f, "1j 52m tersisa"),
                        watch("movie-godzilla-minus-zero", 0.55f, "59m tersisa")
                    )
                ),
                poster(
                    "Rilis Baru",
                    listOf(
                        "movie-avengers-doomsday", "movie-dune-bagian-tiga",
                        "movie-the-hunger-games-sunrise-on-the-reaping", "movie-wildwood",
                        "movie-i-play-rocky", "movie-how-to-rob-a-bank", "movie-paper-tiger",
                        "movie-you-can-see-everything", "movie-batman-knightfall-part-2-knightquest",
                        "movie-ramayana-rise-of-a-legend"
                    )
                ),
                poster(
                    "Film Populer",
                    listOf(
                        "movie-dune-part-two", "movie-dune", "movie-godzilla-minus-zero",
                        "movie-spirited-away", "movie-avengers-doomsday", "movie-paper-tiger",
                        "movie-la-bola-negra", "movie-inherit"
                    )
                ),
                poster(
                    "Aksi & Petualangan",
                    listOf(
                        "movie-avengers-doomsday", "movie-batman-knightfall-part-2-knightquest",
                        "movie-ghost-soldier", "movie-paper-tiger", "movie-godzilla-minus-zero",
                        "movie-the-hunger-games-sunrise-on-the-reaping", "movie-how-to-rob-a-bank",
                        "movie-la-bola-negra"
                    )
                ),
                poster(
                    "Sci-Fi & Fantasi",
                    listOf(
                        "movie-dune-part-two", "movie-dune", "movie-dune-bagian-tiga",
                        "movie-avengers-doomsday", "movie-godzilla-minus-zero", "movie-wildwood",
                        "movie-hexed", "movie-ramayana-rise-of-a-legend"
                    )
                ),
                poster(
                    "Animasi Keluarga",
                    listOf(
                        "movie-spirited-away", "movie-wildwood", "movie-ramayana-rise-of-a-legend",
                        "movie-batman-knightfall-part-2-knightquest"
                    )
                ),
                poster(
                    "Drama & Kisah Nyata",
                    listOf(
                        "movie-i-play-rocky", "movie-ebenezer", "movie-zero-a-d-the-birth-of-christ",
                        "movie-la-bola-negra", "movie-inherit", "movie-you-can-see-everything"
                    )
                )
            )
        )
        return AppResult.Success(
            HomeFeed(
                providers = providers,
                sectionsByTab = sectionsByTab,
                heroItems = hero
            )
        )
    }

    private fun poster(title: String, ids: List<String>): HomeSection =
        HomeSection(title = title, items = SampleCatalog.byIds(ids).map { it.toHomeItem() })

    private fun continueWatching(items: List<HomeItem>): HomeSection =
        HomeSection(title = "Lanjutkan Menonton", items = items, layout = HomeSectionLayout.LANDSCAPE)

    private fun watch(id: String, progress: Float, episodeInfo: String): HomeItem =
        item(id).copy(progress = progress, episodeInfo = episodeInfo)

    private fun item(id: String): HomeItem = SampleCatalog.byId(id).toHomeItem()

    private fun SampleContentItem.toHomeItem(): HomeItem = HomeItem(
        id = id,
        title = title,
        subtitle = metaLine,
        badge = badge,
        imageUrl = posterUrl,
        rating = rating,
        year = year,
        genres = genres,
        overview = overview,
        progress = progress,
        episodeInfo = episodeInfo
    )
}
