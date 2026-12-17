package com.streaming.feature.settings.domain

class UpdateSettingsUseCase {
    suspend operator fun invoke(settings: com.streaming.feature.settings.model.AppSettings): Boolean = true
}
