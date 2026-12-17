package com.streaming.feature.mylist.di

import com.streaming.feature.mylist.data.MyListRepositoryImpl
import com.streaming.feature.mylist.domain.MyListRepository

object MyListModule {
    fun provideRepository(): MyListRepository = MyListRepositoryImpl()
}
