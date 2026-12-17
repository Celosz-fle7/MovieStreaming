package com.streaming.feature.settings.di

import com.streaming.feature.settings.data.SettingsRepositoryImpl

object SettingsModule {
    fun provideSettingsRepository(): SettingsRepositoryImpl = SettingsRepositoryImpl()
}
