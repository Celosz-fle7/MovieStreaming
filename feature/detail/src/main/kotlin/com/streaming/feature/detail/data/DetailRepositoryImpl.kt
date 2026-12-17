package com.streaming.feature.detail.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.detail.domain.DetailRepository

class DetailRepositoryImpl : DetailRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
