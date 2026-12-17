package com.streaming.feature.settings.presentation.appearance

import com.streaming.core.mvi.MviViewModel

class AppearanceViewModel : MviViewModel<AppearanceState, AppearanceIntent, com.streaming.core.mvi.MviEffect>(AppearanceState()) {
    override fun reduce(state: AppearanceState, intent: AppearanceIntent): AppearanceState = when (intent) {
        is AppearanceIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
