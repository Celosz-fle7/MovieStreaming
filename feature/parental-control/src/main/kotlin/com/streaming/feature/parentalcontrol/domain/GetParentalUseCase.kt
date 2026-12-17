package com.streaming.feature.parentalcontrol.domain

import com.streaming.core.common.result.AppResult

class GetParentalUseCase(
    private val repository: ParentalRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface ParentalRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
