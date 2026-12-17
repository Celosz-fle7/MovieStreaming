package com.streaming.feature.settings.model

data class ApplicationSettings(
    val notificationsEnabled: Boolean = true,
    val privacyAnalytics: Boolean = true,
    val backgroundSync: Boolean = true,
    val cacheEnabled: Boolean = true,
    val startupAutoLogin: Boolean = true
)