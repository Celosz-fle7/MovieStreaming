package com.streaming.feature.search.presentation

import com.streaming.core.mvi.MviViewModel

class SearchViewModel : MviViewModel<SearchState, SearchIntent, SearchEffect>(SearchState()) {
    override fun reduce(state: SearchState, intent: SearchIntent): SearchState = when (intent) {
        SearchIntent.Load, SearchIntent.Retry -> state.copy(loading = true, error = null)
    }
}
