package com.streaming.core.contract.request

data class CreatePlaybackSessionRequest(
    val contentId: String,
    val episodeId: String? = null,
    val profileId: String,
    val deviceId: String
)

data class UpdateProgressRequest(
    val sessionId: String,
    val positionMs: Long,
    val durationMs: Long
)
