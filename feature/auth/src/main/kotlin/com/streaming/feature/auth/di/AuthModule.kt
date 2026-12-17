package com.streaming.feature.auth.di

import com.streaming.feature.auth.data.AuthRepositoryImpl
import com.streaming.feature.auth.domain.AuthRepository

object AuthModule {
    fun provideRepository(): AuthRepository = AuthRepositoryImpl()
}
