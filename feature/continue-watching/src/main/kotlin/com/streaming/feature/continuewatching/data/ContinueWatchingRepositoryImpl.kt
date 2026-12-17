package com.streaming.feature.continuewatching.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.continuewatching.domain.ContinueWatchingRepository

class ContinueWatchingRepositoryImpl : ContinueWatchingRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
