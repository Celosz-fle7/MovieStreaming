package com.streaming.feature.updatecenter.data.mapper

import com.streaming.feature.updatecenter.presentation.VersionInfo
import org.json.JSONObject

object UpdateMapper {
    fun parse(json: String): VersionInfo? {
        return try {
            val obj = JSONObject(json)
            val notesArray = obj.optJSONArray("releaseNotes")
            val notes = mutableListOf<String>()
            if (notesArray != null) {
                for (i in 0 until notesArray.length()) {
                    val note = notesArray.optString(i)
                    if (note.isNotBlank()) notes.add(note)
                }
            }
            VersionInfo(
                versionCode = obj.optInt("versionCode", 0),
                versionName = obj.optString("versionName", ""),
                mandatory = obj.optBoolean("mandatory", false),
                apkUrl = obj.optString("apkUrl", ""),
                releaseNotes = notes,
                maintenance = obj.optBoolean("maintenance", false),
                maintenanceMessage = obj.optString("maintenanceMessage", "")
            )
        } catch (t: Throwable) {
            null
        }
    }
}
