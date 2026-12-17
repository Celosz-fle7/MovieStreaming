package com.streaming.core.common.result

sealed class AppError(
    val code: String,
    override val message: String
) : Throwable(message) {
    data class Network(val detail: String = "No connection") : AppError("NETWORK", detail)
    data class Timeout(val detail: String = "Request timed out") : AppError("TIMEOUT", detail)
    data class Unauthorized(val detail: String = "Unauthorized") : AppError("UNAUTHORIZED", detail)
    data class Forbidden(val detail: String = "Forbidden") : AppError("FORBIDDEN", detail)
    data class NotFound(val detail: String = "Not found") : AppError("NOT_FOUND", detail)
    data class Server(val status: Int, val detail: String = "Server error") : AppError("SERVER_$status", detail)
    data class Unknown(val detail: String = "Unknown error") : AppError("UNKNOWN", detail)
    data class Validation(val detail: String) : AppError("VALIDATION", detail)
    data class Storage(val detail: String) : AppError("STORAGE", detail)
}
