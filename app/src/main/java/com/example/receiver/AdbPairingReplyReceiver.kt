package com.example.receiver

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbKeyManager
import com.example.adb.AdbPairingClient
import com.example.adb.AdbTlsClient
import com.example.data.PreferencesRepository
import com.example.service.AdbPairingNotificationService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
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

                val keyManager = AdbKeyManager(appContext)
                val pairingResult = AdbPairingClient(keyManager).pair(
                    host = parsed.host,
                    port = parsed.port,
                    pairingCode = parsed.code
                )

                if (pairingResult.isFailure) {
                    val msg = pairingResult.exceptionOrNull()?.message ?: "SPAKE2 pairing failed"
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

                PreferencesRepository(appContext).setPaired(true)

                // Wait briefly for _adb-tls-connect._tcp to advertise if not resolved yet
                var connectEndpoint = AdbDiscoveryCoordinator.latestState().connectEndpoint
                var attempts = 0
                while (connectEndpoint == null && attempts < 16) {
                    delay(250)
                    connectEndpoint = AdbDiscoveryCoordinator.latestState().connectEndpoint
                    attempts++
                }

                if (connectEndpoint != null) {
                    val probeClient = AdbTlsClient(keyManager)
                    runCatching {
                        probeClient.connect(connectEndpoint.host, connectEndpoint.port).getOrThrow()
                    }
                    probeClient.close()
                }

                nm.notify(
                    AdbPairingNotificationService.NOTIFICATION_ID,
                    AdbPairingNotificationService.buildConnectedNotification(
                        context = appContext,
                        connectHost = connectEndpoint?.host,
                        connectPort = connectEndpoint?.port
                    )
                )
                AdbPairingNotificationService.detachAfterSuccess(appContext)
            } finally {
                pendingResult.finish()
            }
        }
    }
}
