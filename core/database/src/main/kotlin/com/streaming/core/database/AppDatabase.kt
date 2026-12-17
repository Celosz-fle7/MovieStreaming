package com.streaming.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.streaming.core.common.constants.AppConstants
import com.streaming.core.database.dao.AccountDao
import com.streaming.core.database.dao.CatalogDao
import com.streaming.core.database.dao.DownloadDao
import com.streaming.core.database.dao.FilterPresetDao
import com.streaming.core.database.dao.ProfileDao
import com.streaming.core.database.dao.ProviderDao
import com.streaming.core.database.dao.WatchHistoryDao
import com.streaming.core.database.entity.AccountEntity
import com.streaming.core.database.entity.CatalogItemEntity
import com.streaming.core.database.entity.DownloadEntity
import com.streaming.core.database.entity.FilterPresetEntity
import com.streaming.core.database.entity.ProfileEntity
import com.streaming.core.database.entity.ProviderEntity
import com.streaming.core.database.entity.WatchHistoryEntity

@Database(
    entities = [
        AccountEntity::class,
        ProfileEntity::class,
        CatalogItemEntity::class,
        ProviderEntity::class,
        WatchHistoryEntity::class,
        DownloadEntity::class,
        FilterPresetEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun profileDao(): ProfileDao
    abstract fun catalogDao(): CatalogDao
    abstract fun providerDao(): ProviderDao
    abstract fun watchHistoryDao(): WatchHistoryDao
    abstract fun downloadDao(): DownloadDao
    abstract fun filterPresetDao(): FilterPresetDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    AppConstants.DATABASE_NAME
                ).fallbackToDestructiveMigration().build().also { instance = it }
            }
    }
}
