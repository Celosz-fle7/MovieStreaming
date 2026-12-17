package com.streaming.feature.settings.presentation.filter

import com.streaming.core.mvi.MviViewModel

class FilterViewModel : MviViewModel<FilterState, FilterIntent, com.streaming.core.mvi.MviEffect>(FilterState()) {
    override fun reduce(state: FilterState, intent: FilterIntent): FilterState = when (intent) {
        is FilterIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
