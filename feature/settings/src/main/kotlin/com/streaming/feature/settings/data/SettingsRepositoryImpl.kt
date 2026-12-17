package com.streaming.feature.settings.data

import com.streaming.feature.settings.model.AppSettings

class SettingsRepositoryImpl(
    private val local: SettingsLocalDataSource = SettingsLocalDataSource()
) {
    fun get(): AppSettings = local.load()
    fun save(settings: AppSettings) = local.save(settings)
}
