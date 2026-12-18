package com.streaming.core.network.newtv

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

data class LibraryItem(
    val id: String,
    val title: String,
    val imageUrl: String = "",
    val meta: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

data class WatchHistoryItem(
    val id: String,
    val episodeId: String = "",
    val title: String,
    val episodeTitle: String = "",
    val imageUrl: String = "",
    val meta: String = "",
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val updatedAt: Long = System.currentTimeMillis()
) {
    val progress: Float
        get() = if (durationMs > 0L) (positionMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f) else 0f
}

object UserLibraryStore {
    private const val PREFS_NAME = "streaming_user_library"
    private const val KEY_SAVED = "saved_list"
    private const val KEY_FAVORITES = "favorites_list"
    private const val KEY_HISTORY = "watch_history"
    private const val MAX_HISTORY = 60

    private var prefs: SharedPreferences? = null

    private val _saved = MutableStateFlow<List<LibraryItem>>(emptyList())
    val saved: StateFlow<List<LibraryItem>> = _saved.asStateFlow()

    private val _favorites = MutableStateFlow<List<LibraryItem>>(emptyList())
    val favorites: StateFlow<List<LibraryItem>> = _favorites.asStateFlow()

    private val _history = MutableStateFlow<List<WatchHistoryItem>>(emptyList())
    val history: StateFlow<List<WatchHistoryItem>> = _history.asStateFlow()

    fun init(context: Context) {
        if (prefs != null) return
        prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        reloadAll()
    }

    private fun reloadAll() {
        val p = prefs ?: return
        _saved.value = decodeLibraryList(p.getString(KEY_SAVED, null))
        _favorites.value = decodeLibraryList(p.getString(KEY_FAVORITES, null))
        _history.value = decodeHistoryList(p.getString(KEY_HISTORY, null))
    }

    fun isSaved(id: String): Boolean = _saved.value.any { it.id == id }

    fun isFavorite(id: String): Boolean = _favorites.value.any { it.id == id }

    fun toggleSaved(item: LibraryItem): Boolean {
        val current = _saved.value.toMutableList()
        val exists = current.any { it.id == item.id }
        if (exists) {
            current.removeAll { it.id == item.id }
        } else {
            current.add(0, item.copy(updatedAt = System.currentTimeMillis()))
        }
        _saved.value = current
        prefs?.edit()?.putString(KEY_SAVED, encodeLibraryList(current))?.apply()
        return !exists
    }

    fun removeSaved(id: String) {
        val next = _saved.value.filterNot { it.id == id }
        _saved.value = next
        prefs?.edit()?.putString(KEY_SAVED, encodeLibraryList(next))?.apply()
    }

    fun toggleFavorite(item: LibraryItem): Boolean {
        val current = _favorites.value.toMutableList()
        val exists = current.any { it.id == item.id }
        if (exists) {
            current.removeAll { it.id == item.id }
        } else {
            current.add(0, item.copy(updatedAt = System.currentTimeMillis()))
        }
        _favorites.value = current
        prefs?.edit()?.putString(KEY_FAVORITES, encodeLibraryList(current))?.apply()
        return !exists
    }

    fun removeFavorite(id: String) {
        val next = _favorites.value.filterNot { it.id == id }
        _favorites.value = next
        prefs?.edit()?.putString(KEY_FAVORITES, encodeLibraryList(next))?.apply()
    }

    fun getHistoryItem(id: String, episodeId: String = ""): WatchHistoryItem? =
        _history.value.firstOrNull {
            it.id == id && (episodeId.isBlank() || it.episodeId == episodeId)
        }

    fun recordHistory(item: WatchHistoryItem) {
        if (item.id.isBlank()) return
        val current = _history.value.filterNot { it.id == item.id }.toMutableList()
        current.add(0, item.copy(updatedAt = System.currentTimeMillis()))
        val trimmed = current.take(MAX_HISTORY)
        _history.value = trimmed
        prefs?.edit()?.putString(KEY_HISTORY, encodeHistoryList(trimmed))?.apply()
    }

    fun removeHistory(id: String) {
        val next = _history.value.filterNot { it.id == id }
        _history.value = next
        prefs?.edit()?.putString(KEY_HISTORY, encodeHistoryList(next))?.apply()
    }

    fun clearHistory() {
        _history.value = emptyList()
        prefs?.edit()?.remove(KEY_HISTORY)?.apply()
    }

    private fun encodeLibraryList(items: List<LibraryItem>): String {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(JSONObject().apply {
                put("id", item.id)
                put("title", item.title)
                put("imageUrl", item.imageUrl)
                put("meta", item.meta)
                put("updatedAt", item.updatedAt)
            })
        }
        return arr.toString()
    }

    private fun decodeLibraryList(raw: String?): List<LibraryItem> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val id = o.optString("id")
                    if (id.isBlank()) continue
                    add(
                        LibraryItem(
                            id = id,
                            title = o.optString("title"),
                            imageUrl = o.optString("imageUrl"),
                            meta = o.optString("meta"),
                            updatedAt = o.optLong("updatedAt", 0L)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun encodeHistoryList(items: List<WatchHistoryItem>): String {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(JSONObject().apply {
                put("id", item.id)
                put("episodeId", item.episodeId)
                put("title", item.title)
                put("episodeTitle", item.episodeTitle)
                put("imageUrl", item.imageUrl)
                put("meta", item.meta)
                put("positionMs", item.positionMs)
                put("durationMs", item.durationMs)
                put("updatedAt", item.updatedAt)
            })
        }
        return arr.toString()
    }

    private fun decodeHistoryList(raw: String?): List<WatchHistoryItem> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val id = o.optString("id")
                    if (id.isBlank()) continue
                    add(
                        WatchHistoryItem(
                            id = id,
                            episodeId = o.optString("episodeId"),
                            title = o.optString("title"),
                            episodeTitle = o.optString("episodeTitle"),
                            imageUrl = o.optString("imageUrl"),
                            meta = o.optString("meta"),
                            positionMs = o.optLong("positionMs", 0L),
                            durationMs = o.optLong("durationMs", 0L),
                            updatedAt = o.optLong("updatedAt", 0L)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }
}
