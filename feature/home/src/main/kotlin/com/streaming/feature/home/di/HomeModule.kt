package com.streaming.feature.home.di

import com.streaming.feature.home.data.HomeRepositoryImpl

object HomeModule {
    fun provideHomeRepository(): HomeRepositoryImpl = HomeRepositoryImpl()
}
