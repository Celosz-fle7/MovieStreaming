package com.streaming.feature.updatecenter.data

class UpdateLocalDataSource {
    private var lastCheckedAt: Long = 0L
    fun saveLastChecked(at: Long) { lastCheckedAt = at }
    fun lastChecked(): Long = lastCheckedAt
}
