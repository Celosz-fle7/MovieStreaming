package com.streaming.feature.profile.presentation

import com.streaming.core.mvi.MviViewModel

class ProfileViewModel : MviViewModel<ProfileState, ProfileIntent, ProfileEffect>(ProfileState()) {
    override fun reduce(state: ProfileState, intent: ProfileIntent): ProfileState = when (intent) {
        is ProfileIntent.SelectProfile -> state.copy(activeProfileId = intent.id)
        is ProfileIntent.CreateProfile -> state.copy(profiles = state.profiles + UserProfile("p${state.profiles.size + 1}", intent.name))
        is ProfileIntent.DeleteProfile -> state.copy(profiles = state.profiles.filterNot { it.id == intent.id })
    }
}
