package com.example.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.PreferencesRepository
import com.example.service.FcmKeepAliveService
import com.example.system.SystemProtectionHelper
import com.example.worker.ProtectionSyncWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootAndProtectionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == Intent.ACTION_LOCKED_BOOT_COMPLETED ||
            action == Intent.ACTION_USER_PRESENT ||
            action == Intent.ACTION_MY_PACKAGE_REPLACED
        ) {
            val pendingResult = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val appCtx = context.applicationContext
                    val prefs = PreferencesRepository(appCtx).preferencesFlow.first()
                    val readyForAutoMaintain = SystemProtectionHelper.isBatteryOptimizationIgnored(appCtx) &&
                        SystemProtectionHelper.hasWriteSettings(appCtx)
                    if (prefs.autoProtectionEnabled || readyForAutoMaintain) {
                        SystemProtectionHelper.enforceMilletWhitelistLocally(
                            appCtx,
                            prefs.selectedPackages
                        )
                        SystemProtectionHelper.wakeFcmNow(appCtx)
                        if (action != Intent.ACTION_USER_PRESENT) {
                            ProtectionSyncWorker.schedule(appCtx)
                        }
                    }
                    if (prefs.persistentNotificationEnabled && action != Intent.ACTION_USER_PRESENT) {
                        FcmKeepAliveService.start(appCtx)
                    }
                } finally {
                    pendingResult.finish()
                }
            }
        }
    }
}
