package com.streaming.feature.updatecenter.presentation

import android.content.Context
import androidx.lifecycle.viewModelScope
import com.streaming.core.mvi.MviViewModel
import com.streaming.feature.updatecenter.domain.CheckAppUpdateUseCase
import com.streaming.feature.updatecenter.integration.UpdateInstaller
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class UpdateViewModel(
    private val checkAppUpdate: CheckAppUpdateUseCase = CheckAppUpdateUseCase()
) : MviViewModel<UpdateState, UpdateIntent, UpdateEffect>(UpdateState()) {

    override fun reduce(state: UpdateState, intent: UpdateIntent): UpdateState = when (intent) {
        UpdateIntent.Check -> state.copy(loading = true, error = null)
        UpdateIntent.StartUpdate -> state.copy(downloading = true, progress = 0)
        UpdateIntent.Dismiss -> state.copy(error = null)
    }

    fun checkUpdate(currentVersionCode: Int, currentVersionName: String) {
        updateState {
            it.copy(
                loading = true,
                error = null,
                currentVersionCode = currentVersionCode,
                currentVersionName = currentVersionName
            )
        }
        viewModelScope.launch {
            val latest = checkAppUpdate()
            updateState { current ->
                if (latest == null) {
                    current.copy(loading = false, error = "Gagal memeriksa pembaruan. Periksa koneksi internet.")
                } else {
                    current.copy(
                        loading = false,
                        latest = latest,
                        updateAvailable = latest.versionCode > currentVersionCode,
                        error = null
                    )
                }
            }
        }
    }

    fun startUpdate(context: Context) {
        val latest = state.value.latest ?: return
        val url = latest.apkUrl
        if (url.isBlank()) {
            sendEffect(UpdateEffect.ShowMessage("Tautan APK pembaruan belum tersedia"))
            return
        }
        val installer = UpdateInstaller(context.applicationContext)
        if (!installer.ensureInstallPermission()) {
            installer.requestInstallPermission()
            sendEffect(
                UpdateEffect.ShowMessage(
                    "Izinkan instal aplikasi dari StreamingVOD, lalu tekan Update Sekarang lagi"
                )
            )
            return
        }
        val fileName = installer.downloadFileName(latest.versionName)
        val cached = installer.findDownloadedApk(fileName)
        if (cached != null) {
            updateState { it.copy(downloading = false, progress = 100) }
            val opened = installer.installApk(cached)
            if (!opened) {
                sendEffect(UpdateEffect.ShowMessage("File APK tidak dapat dibuka"))
            }
            return
        }
        if (state.value.downloading) return
        updateState { it.copy(downloading = true, progress = 0, error = null) }
        viewModelScope.launch {
            try {
                val downloadId = installer.enqueueDownload(url, fileName)
                sendEffect(UpdateEffect.ShowMessage("Mengunduh pembaruan di dalam aplikasi..."))
                while (true) {
                    delay(400)
                    val status = installer.queryStatus(downloadId)
                    updateState { it.copy(progress = status.progress) }
                    if (status.done) {
                        updateState { it.copy(downloading = false, progress = 100) }
                        val opened = installer.installApk(fileName)
                        if (!opened) {
                            sendEffect(UpdateEffect.ShowMessage("File APK tidak dapat dibuka"))
                        }
                        break
                    }
                    if (status.failed) {
                        updateState {
                            it.copy(
                                downloading = false,
                                progress = 0,
                                error = "Gagal mengunduh pembaruan"
                            )
                        }
                        sendEffect(UpdateEffect.ShowMessage("Gagal mengunduh pembaruan"))
                        break
                    }
                }
            } catch (t: Throwable) {
                updateState {
                    it.copy(
                        downloading = false,
                        progress = 0,
                        error = "Gagal memulai unduhan pembaruan"
                    )
                }
                sendEffect(UpdateEffect.ShowMessage("Gagal memulai unduhan pembaruan"))
            }
        }
    }

    fun dismiss() {
        dispatch(UpdateIntent.Dismiss)
    }
}
