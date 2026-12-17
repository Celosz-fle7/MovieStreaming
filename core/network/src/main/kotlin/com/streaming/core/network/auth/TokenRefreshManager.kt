package com.streaming.core.network.auth

interface TokenRefreshManager {
    fun refreshToken(): String?
}

class PlaceholderTokenRefreshManager : TokenRefreshManager {
    override fun refreshToken(): String? = null
}
