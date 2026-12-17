package com.streaming.feature.settings.presentation.account.profiles

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviViewModel

class ProfileViewModel : MviViewModel<ProfileManagementState, ProfileIntent, MviEffect>(ProfileManagementState()) {
    override fun reduce(state: ProfileManagementState, intent: ProfileIntent): ProfileManagementState = state
}
