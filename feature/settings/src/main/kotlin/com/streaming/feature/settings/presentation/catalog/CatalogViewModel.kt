package com.streaming.feature.settings.presentation.catalog

import com.streaming.core.mvi.MviViewModel

class CatalogViewModel : MviViewModel<CatalogState, CatalogIntent, com.streaming.core.mvi.MviEffect>(CatalogState()) {
    override fun reduce(state: CatalogState, intent: CatalogIntent): CatalogState = when (intent) {
        is CatalogIntent.Toggle -> state.copy(values = state.values + (intent.key to intent.value))
    }
}
