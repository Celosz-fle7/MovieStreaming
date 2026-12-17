package com.streaming.feature.profile.domain

import com.streaming.feature.profile.presentation.UserProfile

class GetProfilesUseCase {
    suspend operator fun invoke(): List<UserProfile> =
        listOf(UserProfile("p1", "Main Profile"), UserProfile("p2", "Kids", isKids = true))
}
