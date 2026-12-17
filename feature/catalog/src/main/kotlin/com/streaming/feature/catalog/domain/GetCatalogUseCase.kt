package com.streaming.feature.catalog.domain

import com.streaming.core.common.result.AppResult

class GetCatalogUseCase(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface CatalogRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
