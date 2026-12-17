package com.streaming.core.network.newtv

data class NewTvOtp(
    val ok: Boolean,
    val token: String?,
    val message: String?
)

data class NewTvSlider(
    val id: String,
    val image: String,
    val desc: String,
    val ua: String,
    val title: String
)

data class NewTvShelf(
    val category: String,
    val ids: List<String>,
    val row: String
)

data class NewTvMainFeed(
    val status: String,
    val token: String?,
    val imgCdn: String?,
    val imgCdnV: String?,
    val imgCdnH: String?,
    val imgReferer: String,
    val sliders: List<NewTvSlider>,
    val shelves: List<NewTvShelf>
)

data class NewTvSeason(
    val id: String,
    val label: String,
    val selected: Boolean
)

data class NewTvEpisode(
    val id: String,
    val title: String,
    val ep: String,
    val desc: String,
    val info: List<String>
)

data class NewTvPost(
    val status: String,
    val token: String?,
    val title: String,
    val mainId: String,
    val type: String,
    val year: String,
    val ua: String,
    val runtime: String,
    val desc: String,
    val posterTemplate: String,
    val seasons: List<NewTvSeason>,
    val episodes: List<NewTvEpisode>,
    val suggestIds: List<String>,
    val genres: List<String>,
    val imgReferer: String
) {
    val isSeries: Boolean get() = type == "t"
}

data class NewTvEpisodesPage(
    val episodes: List<NewTvEpisode>,
    val hasNext: Boolean,
    val nextPage: Int
)

data class NewTvPlayback(
    val status: String,
    val videoLink: String?,
    val referer: String,
    val title: String,
    val epTitle: String,
    val message: String?
)

data class NewTvSearchItem(
    val id: String,
    val title: String
)

data class NewTvSearchResult(
    val status: String,
    val items: List<NewTvSearchItem>
)
