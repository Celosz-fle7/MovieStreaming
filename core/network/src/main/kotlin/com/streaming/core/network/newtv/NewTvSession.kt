package com.streaming.core.network.newtv

import android.content.Context

object NewTvSession {
    private const val PREFS = "newtv_session"
    private const val KEY_TOKEN = "usertoken"
    private const val KEY_OTT = "ott"
    private var prefs: android.content.SharedPreferences? = null

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    }

    private fun safePrefs(): android.content.SharedPreferences? {
        if (prefs == null) {
            prefs = appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        }
        return prefs
    }

    private var appContext: Context? = null

    fun attach(context: Context) {
        appContext = context.applicationContext
        prefs = appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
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

    fun hasToken(): Boolean = !token.isNullOrBlank()
}
