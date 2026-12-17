package com.streaming.feature.catalog.presentation

class CatalogReducer {
    fun reduce(state: CatalogState, intent: CatalogIntent): CatalogState = when (intent) {
        CatalogIntent.Load, CatalogIntent.Retry -> state.copy(loading = true)
    }
}
