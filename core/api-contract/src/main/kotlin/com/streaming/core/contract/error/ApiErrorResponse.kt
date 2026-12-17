package com.streaming.core.contract.error

data class ApiErrorResponse(
    val code: String = "UNKNOWN",
    val message: String = "Unknown error",
    val details: Map<String, String> = emptyMap()
)
