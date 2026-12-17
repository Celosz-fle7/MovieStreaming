package com.streaming.feature.updatecenter.presentation

import android.content.Context
import android.os.Build

data class AppVersionInfo(val versionCode: Int, val versionName: String)

fun currentAppVersion(context: Context): AppVersionInfo {
    return try {
        @Suppress("DEPRECATION")
        val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
        val code = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo.longVersionCode.toInt()
        } else {
            @Suppress("DEPRECATION")
            val legacyCode = packageInfo.versionCode
            legacyCode
        }
        AppVersionInfo(
            versionCode = code,
            versionName = packageInfo.versionName ?: "1.0.0"
        )
    } catch (t: Throwable) {
        AppVersionInfo(versionCode = 1, versionName = "1.0.0")
    }
}
