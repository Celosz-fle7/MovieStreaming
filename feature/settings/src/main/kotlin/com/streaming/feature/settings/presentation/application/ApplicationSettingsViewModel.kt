package com.streaming.feature.settings.presentation.application

import com.streaming.core.mvi.MviViewModel

class ApplicationSettingsViewModel : MviViewModel<ApplicationSettingsState, ApplicationSettingsIntent, com.streaming.core.mvi.MviEffect>(ApplicationSettingsState()) {
    override fun reduce(state: ApplicationSettingsState, intent: ApplicationSettingsIntent): ApplicationSettingsState = when (intent) {
        is ApplicationSettingsIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
