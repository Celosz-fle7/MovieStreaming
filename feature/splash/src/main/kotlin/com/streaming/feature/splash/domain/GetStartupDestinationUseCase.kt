package com.streaming.feature.splash.domain

class GetStartupDestinationUseCase {
    operator fun invoke(onboardingDone: Boolean, loggedIn: Boolean): String = when {
        !onboardingDone -> "onboarding"
        !loggedIn -> "auth"
        else -> "home"
    }
}
