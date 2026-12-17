package com.streaming.feature.profile.data

import com.streaming.feature.profile.presentation.UserProfile

class ProfileRepositoryImpl {
    fun profiles(): List<UserProfile> = listOf(UserProfile("p1", "Main Profile"))
}
