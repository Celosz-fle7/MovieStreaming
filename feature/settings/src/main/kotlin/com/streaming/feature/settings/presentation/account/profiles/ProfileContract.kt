package com.streaming.feature.settings.presentation.account.profiles

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class AccountProfile(val id: String, val name: String, val isKids: Boolean = false)
data class ProfileManagementState(val profiles: List<AccountProfile> = listOf(AccountProfile("p1", "Main Profile"), AccountProfile("p2", "Kids", true))) : MviState
sealed interface ProfileIntent : MviIntent { data class Select(val id: String) : ProfileIntent }
