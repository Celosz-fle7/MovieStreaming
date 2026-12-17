package com.streaming.core.network.auth

interface TokenRefreshManager {
    suspend fun refreshToken(): String?
}

class PlaceholderTokenRefreshManager : TokenRefreshManager {
    override suspend fun refreshToken(): String? = null
}
