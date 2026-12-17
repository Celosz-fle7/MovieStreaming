package com.streaming.feature.catalog.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.catalog.domain.CatalogRepository

class CatalogRepositoryImpl : CatalogRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
