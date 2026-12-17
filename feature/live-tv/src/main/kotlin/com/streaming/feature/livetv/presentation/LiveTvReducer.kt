package com.streaming.feature.livetv.presentation

class LiveTvReducer {
    fun reduce(state: LiveTvState, intent: LiveTvIntent): LiveTvState = when (intent) {
        LiveTvIntent.Load, LiveTvIntent.Retry -> state.copy(loading = true)
    }
}
