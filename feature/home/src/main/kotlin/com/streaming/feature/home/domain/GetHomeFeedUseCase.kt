package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeItem
import com.streaming.feature.home.presentation.HomeSection

class GetHomeFeedUseCase {
    suspend operator fun invoke(): AppResult<List<HomeSection>> = AppResult.Success(
        listOf(
            HomeSection("Trending Now", listOf(
                HomeItem("m1", "Night Horizon", "Action", "HD"),
                HomeItem("m2", "Silent City", "Thriller", "4K"),
                HomeItem("m3", "Echo Valley", "Drama"),
                HomeItem("m4", "Last Signal", "Sci-Fi", "NEW")
            )),
            HomeSection("Continue Watching", listOf(
                HomeItem("c1", "Episode 4", "45 min left"),
                HomeItem("c2", "Chapter Two", "12 min left")
            )),
            HomeSection("Recommended For You", listOf(
                HomeItem("r1", "The Long Road", "Adventure"),
                HomeItem("r2", "Paper Moon", "Romance"),
                HomeItem("r3", "Static", "Mystery"),
                HomeItem("r4", "Blue Harbor", "Drama")
            )),
            HomeSection("New Releases", listOf(
                HomeItem("n1", "Fresh Start", "2026", "NEW"),
                HomeItem("n2", "Midnight Run", "2026", "NEW"),
                HomeItem("n3", "Open Water", "2026")
            ))
        )
    )
}
