package com.streaming.feature.settings.presentation.appearance

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class AppearanceState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface AppearanceIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : AppearanceIntent }
