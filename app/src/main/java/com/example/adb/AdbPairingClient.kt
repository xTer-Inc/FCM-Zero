package com.example.adb

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AdbPairingClient(context: Context) {

    private val appContext = context.applicationContext

    suspend fun pair(host: String, port: Int, pairingCode: String): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                val cleanCode = pairingCode.trim()
                require(cleanCode.length == 6 && cleanCode.all { it.isDigit() }) {
                    "Pairing code must be 6 digits"
                }
                require(port in 1..65535) {
                    "Pairing port must be valid (1-65535)"
                }

                val manager = FcmZeroAdbConnectionManager.getInstance(appContext)
                manager.pairDevice(host.trim(), port, cleanCode)
            }
        }
}
