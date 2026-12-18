package com.streaming.feature.home.domain

import com.streaming.core.common.result.AppResult
import com.streaming.feature.home.presentation.HomeItem

class GetTrendingUseCase {
    suspend operator fun invoke(): AppResult<List<HomeItem>> =
        AppResult.Success(emptyList())
}
