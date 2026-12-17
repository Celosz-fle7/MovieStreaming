package com.streaming.feature.settings.presentation.datamanagement

import com.streaming.core.mvi.MviViewModel

class DataSettingsViewModel : MviViewModel<DataSettingsState, DataSettingsIntent, com.streaming.core.mvi.MviEffect>(DataSettingsState()) {
    override fun reduce(state: DataSettingsState, intent: DataSettingsIntent): DataSettingsState = state
}
