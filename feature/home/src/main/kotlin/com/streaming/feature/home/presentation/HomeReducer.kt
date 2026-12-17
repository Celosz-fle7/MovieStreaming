package com.streaming.feature.home.presentation

class HomeReducer {
    fun reduce(state: HomeState, intent: HomeIntent): HomeState = when (intent) {
        HomeIntent.Load, HomeIntent.Refresh -> state.copy(loading = true, error = null)
        is HomeIntent.SelectProvider -> state.copy(selectedProviderId = intent.providerId)
        is HomeIntent.SelectTab -> state.copy(selectedTabId = intent.tabId)
        is HomeIntent.OpenContent -> state
    }
}
