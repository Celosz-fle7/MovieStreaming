package com.streaming.feature.settings.presentation.catalog

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class CatalogState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface CatalogIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : CatalogIntent }
