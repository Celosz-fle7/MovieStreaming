package com.streaming.app

import com.streaming.core.logging.AppLogger

object AppInitializer {
    fun initialize() {
        AppLogger.info("AppInitializer", "StreamingVOD initialized")
    }
}
