package com.streaming.feature.search.di

import com.streaming.feature.search.data.SearchRepositoryImpl
import com.streaming.feature.search.domain.SearchRepository

object SearchModule {
    fun provideRepository(): SearchRepository = SearchRepositoryImpl()
}
