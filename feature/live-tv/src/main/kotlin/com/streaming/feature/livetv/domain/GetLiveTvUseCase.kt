package com.streaming.feature.livetv.domain

import com.streaming.core.common.result.AppResult

class GetLiveTvUseCase(
    private val repository: LiveTvRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface LiveTvRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
