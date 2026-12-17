package com.streaming.feature.detail.presentation

class DetailReducer {
    fun reduce(state: DetailState, intent: DetailIntent): DetailState = when (intent) {
        DetailIntent.Load, DetailIntent.Retry -> state.copy(loading = true)
    }
}
