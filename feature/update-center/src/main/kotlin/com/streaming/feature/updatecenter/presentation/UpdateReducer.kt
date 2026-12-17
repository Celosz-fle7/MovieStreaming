package com.streaming.feature.updatecenter.presentation

class UpdateReducer {
    fun reduce(state: UpdateState, intent: UpdateIntent): UpdateState = when (intent) {
        UpdateIntent.Check -> state.copy(loading = true, error = null)
        UpdateIntent.StartUpdate -> state.copy(downloading = true, progress = 0)
        UpdateIntent.Dismiss -> state.copy(error = null)
    }
}
