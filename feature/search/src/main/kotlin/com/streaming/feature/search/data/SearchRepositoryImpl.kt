package com.streaming.feature.search.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.search.domain.SearchRepository

class SearchRepositoryImpl : SearchRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
