package com.streaming.feature.settings.presentation.provider

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class ProviderState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface ProviderIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : ProviderIntent }
