package com.streaming.feature.livetv.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.livetv.domain.LiveTvRepository

class LiveTvRepositoryImpl : LiveTvRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
