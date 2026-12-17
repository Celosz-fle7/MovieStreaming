package com.streaming.core.contract.response

data class AuthTokenResponse(
    val accessToken: String = "",
    val refreshToken: String = "",
    val expiresIn: Long = 0L,
    val tokenType: String = "Bearer"
)

data class UserAccountResponse(
    val id: String = "",
    val email: String = "",
    val displayName: String = "",
    val status: String = "active",
    val planCode: String? = null
)
