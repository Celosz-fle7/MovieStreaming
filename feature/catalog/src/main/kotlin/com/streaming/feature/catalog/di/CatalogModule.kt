package com.streaming.feature.catalog.di

import com.streaming.feature.catalog.data.CatalogRepositoryImpl
import com.streaming.feature.catalog.domain.CatalogRepository

object CatalogModule {
    fun provideRepository(): CatalogRepository = CatalogRepositoryImpl()
}
