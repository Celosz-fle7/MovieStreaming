package com.streaming.feature.catalog.presentation

import com.streaming.core.mvi.MviViewModel

class CatalogViewModel : MviViewModel<CatalogState, CatalogIntent, CatalogEffect>(CatalogState()) {
    override fun reduce(state: CatalogState, intent: CatalogIntent): CatalogState = when (intent) {
        CatalogIntent.Load, CatalogIntent.Retry -> state.copy(loading = true, error = null)
    }
}
