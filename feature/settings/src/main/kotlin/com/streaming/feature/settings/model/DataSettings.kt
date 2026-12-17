package com.streaming.feature.settings.model

data class DataSettings(
    val cacheLimitMb: Long = 512L,
    val wifiOnlyDownloads: Boolean = true,
    val autoSync: Boolean = true,
    val dataSaverMode: Boolean = false
)