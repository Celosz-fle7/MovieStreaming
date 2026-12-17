package com.streaming.feature.discover.di

import com.streaming.feature.discover.data.DiscoverRepositoryImpl
import com.streaming.feature.discover.domain.DiscoverRepository

object DiscoverModule {
    fun provideRepository(): DiscoverRepository = DiscoverRepositoryImpl()
}
