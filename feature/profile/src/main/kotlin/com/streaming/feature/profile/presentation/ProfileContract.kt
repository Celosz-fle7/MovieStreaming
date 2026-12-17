package com.streaming.feature.profile.presentation

import com.streaming.core.mvi.MviEffect
import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class UserProfile(val id: String, val name: String, val isKids: Boolean = false, val language: String = "id")

data class ProfileState(
    val profiles: List<UserProfile> = listOf(
        UserProfile("p1", "Main Profile"),
        UserProfile("p2", "Kids", isKids = true),
        UserProfile("p3", "Guest")
    ),
    val activeProfileId: String = "p1"
) : MviState

sealed interface ProfileIntent : MviIntent {
    data class SelectProfile(val id: String) : ProfileIntent
    data class CreateProfile(val name: String) : ProfileIntent
    data class DeleteProfile(val id: String) : ProfileIntent
}

sealed interface ProfileEffect : MviEffect { data class ShowMessage(val message: String) : ProfileEffect }
