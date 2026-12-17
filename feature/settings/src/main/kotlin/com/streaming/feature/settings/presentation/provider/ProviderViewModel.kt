package com.streaming.feature.settings.presentation.provider

import com.streaming.core.mvi.MviViewModel

class ProviderViewModel : MviViewModel<ProviderState, ProviderIntent, com.streaming.core.mvi.MviEffect>(ProviderState()) {
    override fun reduce(state: ProviderState, intent: ProviderIntent): ProviderState = when (intent) {
        is ProviderIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
