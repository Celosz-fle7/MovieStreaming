package com.streaming.feature.detail.presentation

import com.streaming.core.mvi.MviViewModel

class DetailViewModel : MviViewModel<DetailState, DetailIntent, DetailEffect>(DetailState()) {
    override fun reduce(state: DetailState, intent: DetailIntent): DetailState = when (intent) {
        DetailIntent.Load, DetailIntent.Retry -> state.copy(loading = true, error = null)
    }
}
