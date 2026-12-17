package com.streaming.platform.tv.navigation

object TvRoute {
    const val HOME = "home"
    const val SEARCH = "search"
    const val UPDATE_CENTER = "update-center"
    const val SETTINGS = "settings"
    const val PROFILE = "profile"
    const val HELP = "help-center"
    const val DETAIL = "detail/{contentId}"
    const val PLAYER = "player/{contentId}/{episodeId}"
    const val MY_LIST = "mylist"
    const val DOWNLOADS = "downloads"
    const val DISCOVER = "discover"
    const val CATALOG = "catalog"
    const val CATALOG_GENRE = "catalog/genre/{genre}"

    fun detail(contentId: String) = "detail/$contentId"
    fun player(contentId: String, episodeId: String = contentId) = "player/${android.net.Uri.encode(contentId)}/${android.net.Uri.encode(episodeId)}"
    fun catalog(genre: String) = "catalog/genre/${android.net.Uri.encode(genre)}"
}
