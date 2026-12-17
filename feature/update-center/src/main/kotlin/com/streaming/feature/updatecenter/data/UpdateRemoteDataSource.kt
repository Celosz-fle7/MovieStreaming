package com.streaming.feature.updatecenter.data

import com.streaming.feature.updatecenter.data.mapper.UpdateMapper
import com.streaming.feature.updatecenter.presentation.VersionInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class UpdateRemoteDataSource(
    private val manifestUrl: String = DEFAULT_MANIFEST_URL
) {
    suspend fun fetchLatest(): VersionInfo? = withContext(Dispatchers.IO) {
        try {
            val connection = (URL(manifestUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 5000
                requestMethod = "GET"
            }
            try {
                if (connection.responseCode !in 200..299) return@withContext null
                val body = connection.inputStream.bufferedReader().use { it.readText() }
                UpdateMapper.parse(body)
            } finally {
                connection.disconnect()
            }
        } catch (t: Throwable) {
            null
        }
    }

    companion object {
        const val DEFAULT_MANIFEST_URL =
            "https://raw.githubusercontent.com/Celosz-fle7/MovieStreaming/main/update.json"
    }
}
