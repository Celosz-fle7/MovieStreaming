package com.streaming.core.network.error

import com.google.gson.JsonParser

object ApiErrorParser {
    fun parseMessage(body: String?): String {
        if (body.isNullOrBlank()) return "Unknown API error"
        return runCatching {
            val json = JsonParser.parseString(body).asJsonObject
            json.get("message")?.asString ?: "Unknown API error"
        }.getOrDefault("Unknown API error")
    }
}
