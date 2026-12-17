package com.streaming.feature.auth.data

import com.streaming.core.common.result.AppResult
import com.streaming.feature.auth.domain.AuthRepository

class AuthRepositoryImpl : AuthRepository {
    override suspend fun loadItems(): AppResult<List<String>> =
        AppResult.Success(listOf("Sample Item 1", "Sample Item 2", "Sample Item 3"))
}
