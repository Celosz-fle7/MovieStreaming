package com.streaming.feature.search.presentation

class SearchReducer {
    fun reduce(state: SearchState, intent: SearchIntent): SearchState = when (intent) {
        SearchIntent.Load, SearchIntent.Retry -> state.copy(loading = true)
    }
}
