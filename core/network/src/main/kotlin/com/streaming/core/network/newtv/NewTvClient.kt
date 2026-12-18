package com.streaming.core.network.newtv

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

class NewTvClient(
    private val baseUrl: String = "https://tv.imgcdn.kim/newtv/"
) {
    private val http: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .writeTimeout(25, TimeUnit.SECONDS)
        .build()

    private fun baseHeaders(): MutableMap<String, String> = mutableMapOf(
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:136.0) Gecko/20100101 Firefox/136.0 /OS.GatuNewTV v1.0",
        "X-Requested-With" to "NetmirrorNewTV v1.0",
        "Pragma" to "no-cache",
        "Cache-Control" to "no-cache, no-store, must-revalidate",
        "Expires" to "0",
        "Accept" to "application/json, text/plain, */*"
    )

    private suspend fun getJson(
        path: String,
        ott: String? = null,
        token: String? = null,
        page: String? = null,
        extra: Map<String, String> = emptyMap()
    ): JsonObject? = withContext(Dispatchers.IO) {
        val headers = baseHeaders()
        ott?.let { headers["ott"] = it }
        token?.let { headers["usertoken"] = it }
        page?.let { headers["page"] = it }
        headers.putAll(extra)
        val request = Request.Builder()
            .url(baseUrl + path)
            .apply { headers.forEach { (k, v) -> header(k, v) } }
            .get()
            .build()
        runCatching {
            http.newCall(request).execute().use { response ->
                val body = response.body?.string().orEmpty()
                if (!response.isSuccessful || body.isBlank()) null else JsonParser.parseString(body).asJsonObject
            }
        }.getOrNull()
    }

    suspend fun requestOtp(otp: String): NewTvOtp {
        val json = getJson("otp.php", extra = mapOf("otp" to otp))
        val status = json?.str("status").orEmpty()
        val token = json?.str("usertoken")?.takeIf { it.isNotBlank() }
        return NewTvOtp(
            ok = status == "ok" && token != null,
            token = token,
            message = if (json == null) "Tidak dapat terhubung ke server" else null
        )
    }

    suspend fun fetchMain(ott: String, page: String, token: String): NewTvMainFeed? {
        val json = getJson("main.php", ott = ott, token = token, page = page) ?: return null
        val referer = json.str("img_referer").ifBlank { "https://net89.cc" }
        val sliders = json.array("slider").mapNotNull { el ->
            val o = el.asObj() ?: return@mapNotNull null
            val id = o.str("id")
            if (id.isBlank()) return@mapNotNull null
            NewTvSlider(
                id = id,
                image = o.str("img"),
                desc = o.str("desc"),
                ua = o.str("ua"),
                title = o.str("title")
            )
        }
        val shelves = json.array("post").mapNotNull { el ->
            val o = el.asObj() ?: return@mapNotNull null
            val ids = o.str("ids").split(',').map { it.trim() }.filter { it.isNotBlank() }
            val cate = o.str("cate")
            if (ids.isEmpty() || cate.isBlank()) return@mapNotNull null
            NewTvShelf(category = cate, ids = ids, row = o.str("row"))
        }
        val feed = NewTvMainFeed(
            status = json.str("status"),
            token = json.str("usertoken").takeIf { it.isNotBlank() },
            imgCdn = json.str("imgcdn").takeIf { it.isNotBlank() },
            imgCdnV = json.str("imgcdn_v").takeIf { it.isNotBlank() },
            imgCdnH = json.str("imgcdn_h").takeIf { it.isNotBlank() },
            imgReferer = referer,
            sliders = sliders,
            shelves = shelves
        )
        if (shelves.isNotEmpty()) {
            NewTvSession.cacheFeed(ott, page, feed)
        }
        return feed
    }

    suspend fun fetchPost(id: String, ott: String, token: String): NewTvPost? {
        val json = getJson("post.php?id=$id", ott = ott, token = token) ?: return null
        val status = json.str("status")
        if (status != "ok") {
            val tokenOut = json.str("usertoken").takeIf { it.isNotBlank() }
            return NewTvPost(
                status = status,
                token = tokenOut,
                title = "", mainId = id, type = "", year = "", ua = "", runtime = "",
                desc = "", posterTemplate = "", seasons = emptyList(), episodes = emptyList(),
                suggestIds = emptyList(), genres = emptyList(), imgReferer = json.str("img_referer")
            )
        }
        val genres = json.array("moredetails").mapNotNull { el ->
            val o = el.asObj() ?: return@mapNotNull null
            if (o.str("k").equals("Genre", ignoreCase = true)) o.str("v") else null
        }.flatMap { it.split(',').map { g -> g.trim() } }.filter { it.isNotBlank() }
        val seasons = json.array("season").mapNotNull { el ->
            val o = el.asObj() ?: return@mapNotNull null
            val sid = o.str("id")
            if (sid.isBlank()) return@mapNotNull null
            NewTvSeason(id = sid, label = o.str("s"), selected = o.bool("selected"))
        }
        return NewTvPost(
            status = status,
            token = json.str("usertoken").takeIf { it.isNotBlank() },
            title = json.str("title"),
            mainId = json.str("main_id").ifBlank { id },
            type = json.str("type"),
            year = json.str("year"),
            ua = json.str("ua"),
            runtime = json.str("runtime"),
            desc = json.str("desc"),
            posterTemplate = json.str("main_poster"),
            seasons = seasons,
            episodes = json.array("episodes").mapNotNull { it.asObj()?.toEpisode() },
            suggestIds = json.array("suggest").mapNotNull { it.asObj()?.str("id")?.takeIf { s -> s.isNotBlank() } },
            genres = genres,
            imgReferer = json.str("img_referer").ifBlank { "https://net89.cc" }
        )
    }

    suspend fun fetchEpisodes(seasonId: String, ott: String, token: String, page: Int = 1): NewTvEpisodesPage {
        val json = getJson("episodes.php?id=$seasonId&page=$page", ott = ott, token = token)
        val episodes = json?.array("episodes")?.mapNotNull { it.asObj()?.toEpisode() }.orEmpty()
        return NewTvEpisodesPage(
            episodes = episodes,
            hasNext = json?.str("nextPageShow") == "1",
            nextPage = json?.str("nextPage")?.toIntOrNull() ?: 0
        )
    }

    suspend fun resolvePlayback(id: String, ott: String, token: String): NewTvPlayback? {
        val json = getJson("player.php?id=$id", ott = ott, token = token) ?: return null
        return NewTvPlayback(
            status = json.str("status"),
            videoLink = json.str("video_link").takeIf { it.isNotBlank() },
            referer = json.str("referer").ifBlank { "https://net89.cc" },
            title = json.str("title"),
            epTitle = json.str("ep_title"),
            message = json.str("error").takeIf { it.isNotBlank() }
        )
    }

    suspend fun search(query: String, ott: String, token: String): NewTvSearchResult? {
        val encoded = java.net.URLEncoder.encode(query, "UTF-8")
        val json = getJson("search.php?s=$encoded", ott = ott, token = token) ?: return null
        val items = json.array("searchResult").mapNotNull { el ->
            val o = el.asObj() ?: return@mapNotNull null
            val id = o.str("id")
            if (id.isBlank()) return@mapNotNull null
            NewTvSearchItem(id = id, title = o.str("t"))
        }
        return NewTvSearchResult(status = json.str("status"), items = items)
    }

    fun posterUrl(template: String?, id: String): String =
        template.orEmpty().replace("------------------", id)

    private fun JsonObject.str(key: String): String = when (val el = get(key)) {
        null, is com.google.gson.JsonNull -> ""
        else -> runCatching { el.asString }.getOrElse { el.toString() }
    }

    private fun JsonObject.bool(key: String): Boolean = when (val el = get(key)) {
        null -> false
        else -> runCatching { el.asBoolean }.getOrElse {
            runCatching { el.asString.equals("true", ignoreCase = true) }.getOrDefault(false)
        }
    }

    private fun JsonObject.array(key: String): List<JsonElement> =
        (get(key) as? JsonArray)?.toList().orEmpty()

    private fun JsonElement.asObj(): JsonObject? = this as? JsonObject

    private fun JsonObject.toEpisode(): NewTvEpisode = NewTvEpisode(
        id = str("id"),
        title = str("t"),
        ep = str("ep"),
        desc = str("ep_desc"),
        info = array("info").mapNotNull { runCatching { it.asString }.getOrNull() }
    )
}
