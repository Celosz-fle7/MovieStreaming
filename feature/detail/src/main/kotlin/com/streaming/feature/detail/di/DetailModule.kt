package com.streaming.feature.detail.di

import com.streaming.feature.detail.data.DetailRepositoryImpl
import com.streaming.feature.detail.domain.DetailRepository

object DetailModule {
    fun provideRepository(): DetailRepository = DetailRepositoryImpl()
}
