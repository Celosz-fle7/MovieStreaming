package com.streaming.core.contract.response

data class HomeFeedResponse(
    val hero: List<CatalogItemResponse> = emptyList(),
    val trending: List<CatalogItemResponse> = emptyList(),
    val continueWatching: List<ContinueWatchingItemResponse> = emptyList(),
    val recommended: List<CatalogItemResponse> = emptyList(),
    val newReleases: List<CatalogItemResponse> = emptyList()
)

data class CatalogItemResponse(
    val id: String = "",
    val title: String = "",
    val type: String = "movie",
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val year: Int? = null,
    val rating: Double? = null,
    val genres: List<String> = emptyList(),
    val overview: String? = null
)

data class CatalogDetailResponse(
    val id: String = "",
    val title: String = "",
    val type: String = "movie",
    val overview: String? = null,
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val year: Int? = null,
    val rating: Double? = null,
    val runtimeMinutes: Int? = null,
    val cast: List<String> = emptyList(),
    val trailerUrl: String? = null,
    val seasons: List<SeasonResponse> = emptyList(),
    val providerIds: List<String> = emptyList()
)

data class SeasonResponse(
    val id: String = "",
    val number: Int = 1,
    val episodes: List<EpisodeResponse> = emptyList()
)

data class EpisodeResponse(
    val id: String = "",
    val number: Int = 1,
    val title: String = "",
    val overview: String? = null,
    val stillUrl: String? = null,
    val durationMinutes: Int? = null
)

data class ContinueWatchingItemResponse(
    val contentId: String = "",
    val title: String = "",
    val episodeId: String? = null,
    val posterUrl: String? = null,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L
)

data class GenreResponse(
    val id: String = "",
    val name: String = "",
    val slug: String = ""
)
