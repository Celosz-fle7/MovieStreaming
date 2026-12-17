package com.streaming.feature.settings.presentation.filter

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class FilterState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface FilterIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : FilterIntent }
