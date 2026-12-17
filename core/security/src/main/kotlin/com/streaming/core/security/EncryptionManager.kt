package com.streaming.core.security

import android.util.Base64
import java.security.MessageDigest

class EncryptionManager {
    fun hash(value: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(value.toByteArray())
        return Base64.encodeToString(digest, Base64.NO_WRAP)
    }
}
