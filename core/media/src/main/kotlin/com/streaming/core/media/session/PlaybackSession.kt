package com.streaming.core.media.session

data class PlaybackSession(
    val sessionId: String,
    val contentId: String,
    val manifestUrl: String,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val playing: Boolean = false
)
