package com.streaming.feature.search.domain

import com.streaming.core.common.result.AppResult

class GetSearchUseCase(
    private val repository: SearchRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface SearchRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
