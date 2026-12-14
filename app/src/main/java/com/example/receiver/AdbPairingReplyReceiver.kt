package com.example.receiver

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbPairingClient
import com.example.adb.AdbTlsClient
import com.example.data.PreferencesRepository
import com.example.service.AdbPairingNotificationService
import com.example.worker.ProtectionSyncWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AdbPairingReplyReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_PAIRING_REPLY = "com.xter.fcmzero.ACTION_PAIRING_REPLY"
        const val KEY_PAIRING_REPLY = "key_adb_pairing_reply"
    }

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != ACTION_PAIRING_REPLY) return
        val replyText = RemoteInput.getResultsFromIntent(intent)
            ?.getCharSequence(KEY_PAIRING_REPLY)
            ?.toString()
            ?.trim()
            ?: return

        val pendingResult = goAsync()
        val appContext = context.applicationContext
        val nm = appContext.getSystemService(NotificationManager::class.java)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val nsdState = AdbDiscoveryCoordinator.latestState()
                val discoveredPairing = nsdState.pairingEndpoint
                val activeHost = discoveredPairing?.host
                    ?: AdbDiscoveryCoordinator.latestDiscoveredHost
                    ?: "127.0.0.1"
                val activePort = discoveredPairing?.port
                    ?: AdbDiscoveryCoordinator.latestDiscoveredPort
                val parsed = AdbDiscoveryCoordinator.parsePairingReplyInput(
                    rawInput = replyText,
                    fallbackHost = activeHost,
                    fallbackPort = activePort
                )

                if (parsed == null) {
                    nm.notify(
                        AdbPairingNotificationService.NOTIFICATION_ID,
                        AdbPairingNotificationService.buildInteractiveNotification(
                            context = appContext,
                            pairingEndpoint = discoveredPairing,
                            errorMessage = if (discoveredPairing == null) {
                                "Chưa thấy cổng mDNS, hãy nhập 'port code' (vd: 37123 123456)"
                            } else {
                                "Mã phải gồm 6 chữ số (hoặc 'port code')"
                            }
                        )
                    )
                    return@launch
                }

                nm.notify(
                    AdbPairingNotificationService.NOTIFICATION_ID,
                    AdbPairingNotificationService.buildWorkingNotification(
                        context = appContext,
                        host = parsed.host,
                        port = parsed.port
                    )
                )

                val pairingResult = AdbPairingClient(appContext).pair(
                    host = parsed.host,
                    port = parsed.port,
                    pairingCode = parsed.code
                )

                if (pairingResult.isFailure) {
                    val msg = pairingResult.exceptionOrNull()?.message ?: "Wireless ADB pairing failed"
                    nm.notify(
                        AdbPairingNotificationService.NOTIFICATION_ID,
                        AdbPairingNotificationService.buildInteractiveNotification(
                            context = appContext,
                            pairingEndpoint = discoveredPairing,
                            errorMessage = msg
                        )
                    )
                    return@launch
                }

                val prefsRepo = PreferencesRepository(appContext)
                prefsRepo.setPaired(true)

                // Wait for _adb-tls-connect._tcp to resolve if not immediately available
                var connectEndpoint = AdbDiscoveryCoordinator.latestState().connectEndpoint
                var attempts = 0
                while (connectEndpoint == null && attempts < 24) {
                    delay(250)
                    connectEndpoint = AdbDiscoveryCoordinator.latestState().connectEndpoint
                    attempts++
                }

                var fixApplied = false
                if (connectEndpoint != null) {
                    val selectedPackages = runCatching {
                        prefsRepo.preferencesFlow.first().selectedPackages.toList()
                    }.getOrDefault(emptyList())

                    val summary = AdbTlsClient(appContext).applyFullFixAndSecureDevice(
                        host = connectEndpoint.host,
                        port = connectEndpoint.port,
                        selectedPackages = selectedPackages,
                        onProgress = { progress ->
                            nm.notify(
                                AdbPairingNotificationService.NOTIFICATION_ID,
                                AdbPairingNotificationService.buildWorkingNotification(
                                    context = appContext,
                                    host = connectEndpoint.host,
                                    port = connectEndpoint.port,
                                    detail = "${progress.stepIndex}/${progress.totalSteps}: ${progress.currentLabel}"
                                )
                            )
                        }
                    )
                    if (summary.writeSecureSettingsGranted) {
                        prefsRepo.setAutoProtection(true)
                        ProtectionSyncWorker.schedule(appContext)
                    }
                    AdbDiscoveryCoordinator.publishFixSummary(summary)
                    fixApplied = summary.error == null
                }

                nm.notify(
                    AdbPairingNotificationService.NOTIFICATION_ID,
                    AdbPairingNotificationService.buildConnectedNotification(
                        context = appContext,
                        connectHost = connectEndpoint?.host,
                        connectPort = connectEndpoint?.port,
                        fixApplied = fixApplied
                    )
                )
                AdbPairingNotificationService.detachAfterSuccess(appContext)
            } finally {
                pendingResult.finish()
            }
        }
    }
}
