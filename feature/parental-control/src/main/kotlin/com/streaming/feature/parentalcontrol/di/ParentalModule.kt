package com.streaming.feature.parentalcontrol.di

import com.streaming.feature.parentalcontrol.data.ParentalRepositoryImpl
import com.streaming.feature.parentalcontrol.domain.ParentalRepository

object ParentalModule {
    fun provideRepository(): ParentalRepository = ParentalRepositoryImpl()
}
