package com.streaming.feature.continuewatching.di

import com.streaming.feature.continuewatching.data.ContinueWatchingRepositoryImpl
import com.streaming.feature.continuewatching.domain.ContinueWatchingRepository

object ContinueWatchingModule {
    fun provideRepository(): ContinueWatchingRepository = ContinueWatchingRepositoryImpl()
}
