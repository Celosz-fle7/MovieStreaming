package com.streaming.feature.livetv.presentation

import com.streaming.core.mvi.MviViewModel

class LiveTvViewModel : MviViewModel<LiveTvState, LiveTvIntent, LiveTvEffect>(LiveTvState()) {
    override fun reduce(state: LiveTvState, intent: LiveTvIntent): LiveTvState = when (intent) {
        LiveTvIntent.Load, LiveTvIntent.Retry -> state.copy(loading = true, error = null)
    }
}
