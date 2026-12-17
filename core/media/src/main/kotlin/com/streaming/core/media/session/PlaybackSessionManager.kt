package com.streaming.core.media.session

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlaybackSessionManager {
    private val _session = MutableStateFlow<PlaybackSession?>(null)
    val session: StateFlow<PlaybackSession?> = _session.asStateFlow()

    fun start(session: PlaybackSession) {
        _session.value = session.copy(playing = true)
    }

    fun updateProgress(positionMs: Long, durationMs: Long) {
        _session.value = _session.value?.copy(positionMs = positionMs, durationMs = durationMs)
    }

    fun end() {
        _session.value = null
    }
}
