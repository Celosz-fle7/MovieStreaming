package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeFeed
import com.streaming.feature.home.presentation.HomeItem
import com.streaming.feature.home.presentation.HomeProvider
import com.streaming.feature.home.presentation.HomeSection

class GetHomeFeedUseCase {
    suspend operator fun invoke(): AppResult<HomeFeed> {
        val providers = listOf(
            HomeProvider("nf", "Netflix", "https://tv.imgcdn.kim/newtv/img/nf.webp"),
            HomeProvider("pv", "Prime Video", "https://tv.imgcdn.kim/newtv/img/pv.webp"),
            HomeProvider("hs", "Disney+ Hotstar", "https://tv.imgcdn.kim/newtv/img/hs.jpg")
        )
        val sectionsByTab = mapOf(
            "all" to listOf(
                section("Top 10 Hari Ini", "all-top", "4K"),
                section("Trending Sekarang", "all-trend", "HD"),
                section("K-Dramas", "all-kdrama", null),
                section("Action & Adventure", "all-action", "HD"),
                section("Anime", "all-anime", null),
                section("Horror Movies", "all-horror", "4K")
            ),
            "show" to listOf(
                section("TV Series Populer", "show-pop", "HD"),
                section("K-Dramas", "show-kdrama", null),
                section("Crime TV Shows", "show-crime", null),
                section("Anime Series", "show-anime", "NEW"),
                section("Comedy Series", "show-comedy", null),
                section("Mystery & Thriller TV", "show-mystery", "HD")
            ),
            "movie" to listOf(
                section("Action Movies", "movie-action", "4K"),
                section("Horror Movies", "movie-horror", "HD"),
                section("Comedy Movies", "movie-comedy", null),
                section("Sci-Fi Movies", "movie-scifi", "NEW"),
                section("Romance Movies", "movie-romance", null),
                section("Blockbuster Movies", "movie-blockbuster", "4K")
            )
        )
        return AppResult.Success(HomeFeed(providers = providers, sectionsByTab = sectionsByTab))
    }

    private fun section(title: String, prefix: String, badge: String?): HomeSection {
        val start = prefix.length % SAMPLE_TITLES.size
        val items = SAMPLE_TITLES.indices.map { index ->
            val name = SAMPLE_TITLES[(start + index) % SAMPLE_TITLES.size]
            HomeItem(
                id = "$prefix-${index + 1}",
                title = name,
                subtitle = title,
                badge = badge
            )
        }
        return HomeSection(title = title, items = items)
    }

    private companion object {
        val SAMPLE_TITLES = listOf(
            "Night Horizon",
            "Silent City",
            "Echo Valley",
            "Last Signal",
            "The Long Road",
            "Paper Moon",
            "Blue Harbor",
            "Midnight Run"
        )
    }
}
