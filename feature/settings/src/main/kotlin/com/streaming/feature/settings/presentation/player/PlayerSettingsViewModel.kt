package com.streaming.feature.settings.presentation.player

import com.streaming.core.mvi.MviViewModel

class PlayerSettingsViewModel : MviViewModel<PlayerSettingsState, PlayerSettingsIntent, com.streaming.core.mvi.MviEffect>(PlayerSettingsState()) {
    override fun reduce(state: PlayerSettingsState, intent: PlayerSettingsIntent): PlayerSettingsState = when (intent) {
        is PlayerSettingsIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
