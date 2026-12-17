package com.streaming.core.analytics

interface AnalyticsTracker {
    fun track(event: String, params: Map<String, String> = emptyMap())
}

class PlaceholderAnalyticsTracker : AnalyticsTracker {
    private val events = mutableListOf<Pair<String, Map<String, String>>>()
    override fun track(event: String, params: Map<String, String>) {
        events.add(event to params)
    }
}
