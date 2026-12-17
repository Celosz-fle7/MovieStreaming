package com.streaming.feature.settings.data

import com.streaming.feature.settings.model.AppSettings

class SettingsLocalDataSource {
    private var settings = AppSettings()
    fun load(): AppSettings = settings
    fun save(value: AppSettings) { settings = value }
}
