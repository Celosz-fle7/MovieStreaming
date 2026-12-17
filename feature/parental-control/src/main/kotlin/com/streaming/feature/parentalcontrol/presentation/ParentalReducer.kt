package com.streaming.feature.parentalcontrol.presentation

class ParentalReducer {
    fun reduce(state: ParentalState, intent: ParentalIntent): ParentalState = when (intent) {
        ParentalIntent.Load, ParentalIntent.Retry -> state.copy(loading = true)
    }
}
