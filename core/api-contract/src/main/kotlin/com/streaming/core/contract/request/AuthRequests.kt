package com.streaming.core.contract.request

data class LoginRequest(
    val email: String,
    val password: String,
    val deviceId: String
)

data class RegisterRequest(
    val email: String,
    val password: String,
    val displayName: String
)

data class RefreshTokenRequest(
    val refreshToken: String
)

data class LogoutRequest(
    val refreshToken: String? = null
)
