package com.streaming.feature.updatecenter.integration

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import androidx.core.content.FileProvider
import java.io.File

data class DownloadStatus(
    val done: Boolean = false,
    val failed: Boolean = false,
    val progress: Int = 0
)

class UpdateInstaller(context: Context) {
    private val appContext = context.applicationContext
    private val downloadManager =
        appContext.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

    fun downloadFileName(versionName: String): String {
        val safe = versionName.replace(Regex("[^A-Za-z0-9._-]"), "_")
        return "streamingvod-$safe.apk"
    }

    fun findDownloadedApk(fileName: String): String? {
        val dir = appContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: return null
        val file = File(dir, fileName)
        return if (file.exists() && file.length() > 0L) fileName else null
    }

    fun ensureInstallPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            appContext.packageManager.canRequestPackageInstalls()
        } else {
            true
        }
    }

    fun requestInstallPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                val intent = Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${appContext.packageName}")
                ).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                appContext.startActivity(intent)
            } catch (t: Throwable) {
                Unit
            }
        }
    }

    fun enqueueDownload(apkUrl: String, fileName: String): Long {
        val request = DownloadManager.Request(Uri.parse(apkUrl))
            .setTitle("Pembaruan StreamingVOD")
            .setDescription("Mengunduh $fileName")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalFilesDir(appContext, Environment.DIRECTORY_DOWNLOADS, fileName)
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(true)
        return downloadManager.enqueue(request)
    }

    fun queryStatus(downloadId: Long): DownloadStatus {
        val cursor = downloadManager.query(
            DownloadManager.Query().setFilterById(downloadId)
        ) ?: return DownloadStatus()
        return cursor.use { c ->
            if (!c.moveToFirst()) return@use DownloadStatus()
            val status = c.getInt(c.getColumnIndex(DownloadManager.COLUMN_STATUS))
            val downloaded = c.getLong(c.getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR))
            val total = c.getLong(c.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES))
            val progress = if (total > 0L) {
                ((downloaded * 100) / total).toInt().coerceIn(0, 100)
            } else {
                0
            }
            DownloadStatus(
                done = status == DownloadManager.STATUS_SUCCESSFUL,
                failed = status == DownloadManager.STATUS_FAILED,
                progress = progress
            )
        }
    }

    fun installApk(fileName: String): Boolean {
        val dir = appContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: return false
        val file = File(dir, fileName)
        if (!file.exists()) return false
        return try {
            val uri = FileProvider.getUriForFile(
                appContext,
                "${appContext.packageName}.fileprovider",
                file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            appContext.startActivity(intent)
            true
        } catch (t: Throwable) {
            false
        }
    }
}
