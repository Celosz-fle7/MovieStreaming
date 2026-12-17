package com.streaming.feature.discover.domain

import com.streaming.core.common.result.AppResult

class GetDiscoverUseCase(
    private val repository: DiscoverRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface DiscoverRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
