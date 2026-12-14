package com.example.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.app.RemoteInput
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbEndpoint
import com.example.receiver.AdbPairingReplyReceiver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class AdbPairingNotificationService : Service() {

    companion object {
        const val CHANNEL_ID = "fcm_zero_adb_pairing"
        const val NOTIFICATION_ID = 2002
        const val ACTION_START = "com.xter.fcmzero.ACTION_START_PAIRING_NOTIFICATION"
        const val ACTION_STOP = "com.xter.fcmzero.ACTION_STOP_PAIRING_NOTIFICATION"
        const val ACTION_PAIRING_COMPLETED = "com.xter.fcmzero.ACTION_PAIRING_COMPLETED"

        @Volatile
        var isRunning: Boolean = false
            private set

        fun start(context: Context) {
            val intent = Intent(context, AdbPairingNotificationService::class.java).apply {
                action = ACTION_START
            }
            ContextCompat.startForegroundService(context, intent)
        }

        fun stop(context: Context) {
            val intent = Intent(context, AdbPairingNotificationService::class.java).apply {
                action = ACTION_STOP
            }
            context.startService(intent)
        }

        fun detachAfterSuccess(context: Context) {
            val intent = Intent(context, AdbPairingNotificationService::class.java).apply {
                action = ACTION_PAIRING_COMPLETED
            }
            runCatching { context.startService(intent) }
        }

        fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val nm = context.getSystemService(NotificationManager::class.java)
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    context.getString(R.string.notification_channel_pairing),
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = context.getString(R.string.notification_channel_pairing_desc)
                    enableVibration(false)
                }
                nm.createNotificationChannel(channel)
            }
        }

        fun buildInteractiveNotification(
            context: Context,
            pairingEndpoint: AdbEndpoint?,
            errorMessage: String? = null
        ): Notification {
            ensureChannel(context)

            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val contentPendingIntent = PendingIntent.getActivity(
                context,
                201,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val replyIntent = Intent(context, AdbPairingReplyReceiver::class.java).apply {
                action = AdbPairingReplyReceiver.ACTION_PAIRING_REPLY
            }
            val replyFlags = PendingIntent.FLAG_UPDATE_CURRENT or
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) PendingIntent.FLAG_MUTABLE else 0
            val replyPendingIntent = PendingIntent.getBroadcast(
                context,
                202,
                replyIntent,
                replyFlags
            )

            val remoteInput = RemoteInput.Builder(AdbPairingReplyReceiver.KEY_PAIRING_REPLY)
                .setLabel(context.getString(R.string.notification_pairing_action_label))
                .build()

            val replyAction = NotificationCompat.Action.Builder(
                R.drawable.ic_stat_bell,
                context.getString(R.string.notification_pairing_action_label),
                replyPendingIntent
            )
                .addRemoteInput(remoteInput)
                .setAllowGeneratedReplies(false)
                .build()

            val stopIntent = Intent(context, AdbPairingNotificationService::class.java).apply {
                action = ACTION_STOP
            }
            val stopPendingIntent = PendingIntent.getService(
                context,
                203,
                stopIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val title = when {
                errorMessage != null -> "Pairing error: $errorMessage"
                pairingEndpoint != null -> context.getString(
                    R.string.notification_pairing_found_title,
                    pairingEndpoint.port
                )
                else -> context.getString(R.string.notification_pairing_searching_title)
            }

            val body = when {
                errorMessage != null -> "Nhập lại mã 6 số (hoặc 'port code', vd: 37123 123456)."
                pairingEndpoint != null -> context.getString(R.string.notification_pairing_found_text)
                else -> context.getString(R.string.notification_pairing_searching_text)
            }

            return NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_bell)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setOnlyAlertOnce(pairingEndpoint == null && errorMessage == null)
                .setOngoing(true)
                .setContentIntent(contentPendingIntent)
                .addAction(replyAction)
                .addAction(
                    R.drawable.ic_stat_bell,
                    context.getString(R.string.notification_pairing_stop),
                    stopPendingIntent
                )
                .build()
        }

        fun buildWorkingNotification(
            context: Context,
            host: String,
            port: Int,
            detail: String = "Đang xác thực Wireless ADB & áp dụng Full Fix..."
        ): Notification {
            ensureChannel(context)
            return NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_bell)
                .setContentTitle("Đang xử lý $host:$port...")
                .setContentText(detail)
                .setStyle(NotificationCompat.BigTextStyle().bigText(detail))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setOnlyAlertOnce(true)
                .setProgress(0, 0, true)
                .setOngoing(true)
                .build()
        }

        fun buildConnectedNotification(
            context: Context,
            connectHost: String?,
            connectPort: Int?,
            fixApplied: Boolean = false
        ): Notification {
            ensureChannel(context)
            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val contentPendingIntent = PendingIntent.getActivity(
                context,
                204,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val title = if (fixApplied) {
                "Đã cấp Full Quyền & Ngắt Wireless ADB!"
            } else {
                context.getString(R.string.notification_pairing_connected_title)
            }

            val detail = when {
                fixApplied -> "Đã gộp app vào MILLET_NO_RESTRICT_APP, cấu hình GMS & ngắt ADB cho Banking/VNeID. Chạm để kiểm tra Tùy chọn nhà phát triển."
                connectHost != null && connectPort != null ->
                    context.getString(R.string.notification_pairing_connected_text, connectHost, connectPort)
                else -> "Đã ghép nối thành công! Chạm để quay lại FCM Zero."
            }

            return NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_bell)
                .setContentTitle(title)
                .setContentText(detail)
                .setStyle(NotificationCompat.BigTextStyle().bigText(detail))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setOngoing(false)
                .setContentIntent(contentPendingIntent)
                .build()
        }
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var lastAnnouncedPort: Int? = null

    override fun onCreate() {
        super.onCreate()
        ensureChannel(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> {
                isRunning = false
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_PAIRING_COMPLETED -> {
                isRunning = false
                stopForeground(STOP_FOREGROUND_DETACH)
                stopSelf()
                return START_NOT_STICKY
            }
        }

        val discovery = AdbDiscoveryCoordinator.startDiscovery(applicationContext)
        val initialNotification = buildInteractiveNotification(
            context = this,
            pairingEndpoint = discovery.state.value.pairingEndpoint
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFICATION_ID,
                initialNotification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
            )
        } else {
            startForeground(NOTIFICATION_ID, initialNotification)
        }
        isRunning = true

        scope.launch {
            discovery.state.collectLatest { nsdState ->
                AdbDiscoveryCoordinator.updateStateSnapshot(nsdState)
                val ep = nsdState.pairingEndpoint
                if (ep != null && ep.port != lastAnnouncedPort) {
                    lastAnnouncedPort = ep.port
                    val nm = getSystemService(NotificationManager::class.java)
                    nm.notify(
                        NOTIFICATION_ID,
                        buildInteractiveNotification(applicationContext, ep)
                    )
                } else if (ep == null && lastAnnouncedPort != null) {
                    lastAnnouncedPort = null
                    val nm = getSystemService(NotificationManager::class.java)
                    nm.notify(
                        NOTIFICATION_ID,
                        buildInteractiveNotification(applicationContext, null)
                    )
                }
            }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        isRunning = false
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
