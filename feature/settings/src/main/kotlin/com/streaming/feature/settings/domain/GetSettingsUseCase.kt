package com.streaming.feature.settings.domain

class GetSettingsUseCase {
    suspend operator fun invoke(): com.streaming.feature.settings.model.AppSettings = com.streaming.feature.settings.model.AppSettings()
}
