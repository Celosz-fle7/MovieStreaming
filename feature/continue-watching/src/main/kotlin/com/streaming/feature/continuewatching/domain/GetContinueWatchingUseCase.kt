package com.streaming.feature.continuewatching.domain

import com.streaming.core.common.result.AppResult

class GetContinueWatchingUseCase(
    private val repository: ContinueWatchingRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface ContinueWatchingRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
