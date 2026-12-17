package com.streaming.feature.livetv.di

import com.streaming.feature.livetv.data.LiveTvRepositoryImpl
import com.streaming.feature.livetv.domain.LiveTvRepository

object LiveTvModule {
    fun provideRepository(): LiveTvRepository = LiveTvRepositoryImpl()
}
