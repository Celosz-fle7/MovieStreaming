package com.streaming.core.security

import android.content.Context

class SecurityManager(context: Context) {
    val tokenStorage: SecureTokenStorage = SecureTokenStorage(context)
    val encryption: EncryptionManager = EncryptionManager()

    fun isLoggedIn(): Boolean = !tokenStorage.getAccessToken().isNullOrBlank()

    fun logout() {
        tokenStorage.clear()
    }
}
