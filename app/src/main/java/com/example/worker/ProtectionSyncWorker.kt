package com.example.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.data.PreferencesRepository
import com.example.system.SystemProtectionHelper
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit

class ProtectionSyncWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    companion object {
        private const val WORK_NAME = "fcm_zero_12h_guard"

        fun schedule(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiresBatteryNotLow(true)
                .build()
            val request = PeriodicWorkRequestBuilder<ProtectionSyncWorker>(
                12, TimeUnit.HOURS
            )
                .setConstraints(constraints)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
        }

        fun cancel(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
        }
    }

    override suspend fun doWork(): Result {
        val prefs = PreferencesRepository(applicationContext).preferencesFlow.first()
        val canAutoMaintain = SystemProtectionHelper.isBatteryOptimizationIgnored(applicationContext) &&
            SystemProtectionHelper.hasWriteSettings(applicationContext)
        if (prefs.autoProtectionEnabled || canAutoMaintain) {
            SystemProtectionHelper.enforceMilletWhitelistLocally(
                applicationContext,
                prefs.selectedPackages
            )
            SystemProtectionHelper.wakeFcmNow(applicationContext)
        }
        return Result.success()
    }
}
