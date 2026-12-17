package com.streaming.feature.auth.domain

import com.streaming.core.common.result.AppResult

class GetAuthUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(): AppResult<List<String>> = repository.loadItems()
}

interface AuthRepository {
    suspend fun loadItems(): AppResult<List<String>>
}
