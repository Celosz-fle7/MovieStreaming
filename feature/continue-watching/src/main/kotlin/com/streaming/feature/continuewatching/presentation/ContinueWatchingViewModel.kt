package com.streaming.feature.continuewatching.presentation

import com.streaming.core.mvi.MviViewModel

class ContinueWatchingViewModel : MviViewModel<ContinueWatchingState, ContinueWatchingIntent, ContinueWatchingEffect>(ContinueWatchingState()) {
    override fun reduce(state: ContinueWatchingState, intent: ContinueWatchingIntent): ContinueWatchingState = when (intent) {
        ContinueWatchingIntent.Load, ContinueWatchingIntent.Retry -> state.copy(loading = true, error = null)
    }
}
