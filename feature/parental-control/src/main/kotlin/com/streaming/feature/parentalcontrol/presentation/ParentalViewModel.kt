package com.streaming.feature.parentalcontrol.presentation

import com.streaming.core.mvi.MviViewModel

class ParentalViewModel : MviViewModel<ParentalState, ParentalIntent, ParentalEffect>(ParentalState()) {
    override fun reduce(state: ParentalState, intent: ParentalIntent): ParentalState = when (intent) {
        ParentalIntent.Load, ParentalIntent.Retry -> state.copy(loading = true, error = null)
    }
}
