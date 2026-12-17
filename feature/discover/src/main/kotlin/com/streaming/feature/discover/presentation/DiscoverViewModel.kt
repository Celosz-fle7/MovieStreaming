package com.streaming.feature.discover.presentation

import com.streaming.core.mvi.MviViewModel

class DiscoverViewModel : MviViewModel<DiscoverState, DiscoverIntent, DiscoverEffect>(DiscoverState()) {
    override fun reduce(state: DiscoverState, intent: DiscoverIntent): DiscoverState = when (intent) {
        DiscoverIntent.Load, DiscoverIntent.Retry -> state.copy(loading = true, error = null)
    }
}
