package com.streaming.feature.discover.presentation

class DiscoverReducer {
    fun reduce(state: DiscoverState, intent: DiscoverIntent): DiscoverState = when (intent) {
        DiscoverIntent.Load, DiscoverIntent.Retry -> state.copy(loading = true)
    }
}
