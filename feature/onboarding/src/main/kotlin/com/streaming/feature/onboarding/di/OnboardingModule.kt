package com.streaming.feature.onboarding.di

import com.streaming.feature.onboarding.data.OnboardingRepositoryImpl
import com.streaming.feature.onboarding.domain.OnboardingRepository

object OnboardingModule {
    fun provideRepository(): OnboardingRepository = OnboardingRepositoryImpl()
}
