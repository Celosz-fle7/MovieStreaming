package com.streaming.feature.settings.presentation.application

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class ApplicationSettingsState(val values: Map<String, Boolean> = emptyMap()) : MviState
sealed interface ApplicationSettingsIntent : MviIntent { data class Toggle(val key: String, val value: Boolean) : ApplicationSettingsIntent }
