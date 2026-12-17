package com.streaming.feature.detail.domain

import com.streaming.core.common.result.AppResult

class GetDetailUseCase(
    private val repository: DetailRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface DetailRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
