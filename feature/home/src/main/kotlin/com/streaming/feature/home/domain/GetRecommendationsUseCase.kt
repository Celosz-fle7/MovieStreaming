package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeItem

class GetRecommendationsUseCase {
    suspend operator fun invoke(profileId: String): AppResult<List<HomeItem>> =
        AppResult.Success(listOf(HomeItem("r1", "The Long Road"), HomeItem("r2", "Paper Moon")))
}
