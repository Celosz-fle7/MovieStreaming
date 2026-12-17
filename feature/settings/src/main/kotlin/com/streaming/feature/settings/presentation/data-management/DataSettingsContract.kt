package com.streaming.feature.settings.presentation.datamanagement

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class DataSettingsState(val storageUsedMb: Long = 128L, val cacheLimitMb: Long = 512L) : MviState
sealed interface DataSettingsIntent : MviIntent { data object ClearCache : DataSettingsIntent }
