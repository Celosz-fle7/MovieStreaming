package com.streaming.feature.settings.model

data class CatalogSettings(
    val showMovies: Boolean = true,
    val showSeries: Boolean = true,
    val showEpisodes: Boolean = true,
    val autoUpdateCatalog: Boolean = true,
    val includeUnavailable: Boolean = false
)