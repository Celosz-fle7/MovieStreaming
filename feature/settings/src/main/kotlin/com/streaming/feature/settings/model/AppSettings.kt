package com.streaming.feature.settings.model

data class AppSettings(
    val appearance: AppearanceSettings = AppearanceSettings(),
    val player: PlayerSettings = PlayerSettings(),
    val application: ApplicationSettings = ApplicationSettings(),
    val data: DataSettings = DataSettings(),
    val provider: ProviderSettings = ProviderSettings(),
    val catalog: CatalogSettings = CatalogSettings(),
    val genre: GenreSettings = GenreSettings(),
    val filter: FilterSettings = FilterSettings()
)