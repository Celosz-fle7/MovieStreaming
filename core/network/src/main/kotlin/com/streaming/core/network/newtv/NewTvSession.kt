package com.streaming.core.network.newtv

import android.content.Context

object NewTvSession {
    const val TAB_ALL = "all"
    const val TAB_SHOW = "show"
    const val TAB_MOVIE = "movie"

    private const val PREFS = "newtv_session"
    private const val KEY_TOKEN = "usertoken"
    private const val KEY_OTT = "ott"
    private const val KEY_TAB = "active_home_tab"
    private var prefs: android.content.SharedPreferences? = null
    private var appContext: Context? = null

    // Shared in-memory cache so Back navigation & Explorer/Catalog load instantaneously
    private val feedCache = mutableMapOf<String, NewTvMainFeed>()

    fun init(context: Context) {
        appContext = context.applicationContext
        prefs = appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        UserLibraryStore.init(context)
        AppSettingsStore.init(context)
    }

    private fun safePrefs(): android.content.SharedPreferences? {
        if (prefs == null) {
            val ctx = appContext
            if (ctx != null) {
                prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                UserLibraryStore.init(ctx)
                AppSettingsStore.init(ctx)
            }
        }
        return prefs
    }

    fun attach(context: Context) {
        appContext = context.applicationContext
        prefs = appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        UserLibraryStore.init(context)
        AppSettingsStore.init(context)
    }

    var token: String?
        get() = safePrefs()?.getString(KEY_TOKEN, null)
        set(value) {
            safePrefs()?.edit()?.putString(KEY_TOKEN, value)?.apply()
        }

    var ott: String
        get() = safePrefs()?.getString(KEY_OTT, null) ?: "nf"
        set(value) {
            safePrefs()?.edit()?.putString(KEY_OTT, value)?.apply()
        }

    var activeHomeTab: String
        get() = safePrefs()?.getString(KEY_TAB, null) ?: TAB_ALL
        set(value) {
            safePrefs()?.edit()?.putString(KEY_TAB, value)?.apply()
        }

    fun cacheFeed(ott: String, page: String, feed: NewTvMainFeed) {
        feedCache["$ott:$page"] = feed
    }

    fun getCachedFeed(ott: String, page: String = TAB_ALL): NewTvMainFeed? =
        feedCache["$ott:$page"]

    fun hasToken(): Boolean = !token.isNullOrBlank()
}
