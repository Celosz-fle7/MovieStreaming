package com.streaming.feature.player.data

class PlaybackLocalDataSource {
    private var progressMs: Long = 0L
    fun saveProgress(positionMs: Long) { progressMs = positionMs }
    fun loadProgress(): Long = progressMs
}
