package com.streaming.feature.settings.presentation.account

import com.streaming.core.mvi.MviIntent
import com.streaming.core.mvi.MviState

data class AccountSection(val id: String, val title: String, val subtitle: String)

data class AccountState(
    val sections: List<AccountSection> = listOf(
        AccountSection("overview", "Account Overview", "Identity and account status"),
        AccountSection("profiles", "Profile Management", "Create, edit, delete, switch profile"),
        AccountSection("subscription", "Subscription", "Plan, validity, transactions"),
        AccountSection("security", "Security", "Password, login history, sessions"),
        AccountSection("devices", "Connected Devices", "Phone, TV, active sessions"),
        AccountSection("parental", "Parental Control", "PIN and age rating limits"),
        AccountSection("privacy", "Privacy", "Personal data and consents"),
        AccountSection("preferences", "Watch Preferences", "Language, genres, recommendations"),
        AccountSection("support", "Help & Support", "Help, contact, report problem")
    )
) : MviState
sealed interface AccountIntent : MviIntent { data class OpenSection(val id: String) : AccountIntent }
