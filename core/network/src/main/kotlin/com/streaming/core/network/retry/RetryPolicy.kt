package com.streaming.core.network.retry

data class RetryPolicy(
    val maxAttempts: Int = 3,
    val initialDelayMs: Long = 500L,
    val maxDelayMs: Long = 5_000L,
    val backoffFactor: Double = 2.0
) {
    fun delayForAttempt(attempt: Int): Long {
        val raw = initialDelayMs * Math.pow(backoffFactor, (attempt - 1).coerceAtLeast(0).toDouble())
        return raw.toLong().coerceAtMost(maxDelayMs)
    }
}
