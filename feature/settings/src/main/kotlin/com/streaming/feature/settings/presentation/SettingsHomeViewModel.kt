package com.streaming.feature.settings.presentation

import com.streaming.core.mvi.MviViewModel

class SettingsHomeViewModel : MviViewModel<SettingsHomeState, SettingsHomeIntent, SettingsHomeEffect>(SettingsHomeState()) {
    override fun reduce(state: SettingsHomeState, intent: SettingsHomeIntent): SettingsHomeState = when (intent) {
        is SettingsHomeIntent.OpenCategory -> {
            sendEffect(SettingsHomeEffect.Navigate(intent.route))
            state
        }
        SettingsHomeIntent.OpenAccount -> {
            sendEffect(SettingsHomeEffect.Navigate("settings/account"))
            state
        }
    }
}
