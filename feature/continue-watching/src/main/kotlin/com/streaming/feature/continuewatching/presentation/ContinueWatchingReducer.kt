package com.streaming.feature.continuewatching.presentation

class ContinueWatchingReducer {
    fun reduce(state: ContinueWatchingState, intent: ContinueWatchingIntent): ContinueWatchingState = when (intent) {
        ContinueWatchingIntent.Load, ContinueWatchingIntent.Retry -> state.copy(loading = true)
    }
}
