package com.streaming.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey val id: String,
    val email: String,
    val displayName: String,
    val planCode: String? = null,
    val updatedAt: Long = 0L
)

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val id: String,
    val accountId: String,
    val name: String,
    val avatarUrl: String? = null,
    val isKids: Boolean = false,
    val language: String = "id",
    val maturityRating: String = "all"
)

@Entity(tableName = "catalog_items")
data class CatalogItemEntity(
    @PrimaryKey val id: String,
    val title: String,
    val type: String,
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val year: Int? = null,
    val rating: Double? = null,
    val overview: String? = null,
    val cachedAt: Long = 0L
)

@Entity(tableName = "providers")
data class ProviderEntity(
    @PrimaryKey val id: String,
    val name: String,
    val enabled: Boolean = true,
    val priority: Int = 0,
    val status: String = "unknown",
    val lastSyncAt: String? = null
)

@Entity(tableName = "watch_history")
data class WatchHistoryEntity(
    @PrimaryKey val contentId: String,
    val episodeId: String? = null,
    val title: String = "",
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val updatedAt: Long = 0L
)

@Entity(tableName = "downloads")
data class DownloadEntity(
    @PrimaryKey val id: String,
    val contentId: String,
    val title: String,
    val state: String = "queued",
    val progress: Int = 0,
    val quality: String = "auto",
    val sizeBytes: Long = 0L,
    val localPath: String? = null
)

@Entity(tableName = "filter_presets")
data class FilterPresetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val genre: String? = null,
    val year: Int? = null,
    val country: String? = null,
    val rating: String? = null,
    val provider: String? = null,
    val quality: String? = null,
    val sort: String? = null
)
