package com.streaming.feature.settings.model

data class ProviderSettings(
    val activeProviderId: String = "provider-1",
    val providerPriority: List<String> = listOf("provider-1", "provider-2"),
    val autoSyncProvider: Boolean = true
)