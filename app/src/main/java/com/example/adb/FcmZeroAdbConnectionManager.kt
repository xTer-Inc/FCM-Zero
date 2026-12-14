package com.example.adb

import android.content.Context
import android.os.Build
import io.github.muntashirakon.adb.AbsAdbConnectionManager
import java.io.ByteArrayOutputStream
import java.nio.charset.StandardCharsets
import java.security.PrivateKey
import java.security.cert.Certificate
import java.util.concurrent.TimeUnit

class FcmZeroAdbConnectionManager private constructor(
    context: Context
) : AbsAdbConnectionManager() {

    private val appContext = context.applicationContext
    private val keyManager = AdbKeyManager(appContext)

    init {
        api = Build.VERSION.SDK_INT
        setTimeout(15, TimeUnit.SECONDS)
        setThrowOnUnauthorised(false)
    }

    override fun getPrivateKey(): PrivateKey =
        keyManager.getOrCreateCredentials().keyPair.private

    override fun getCertificate(): Certificate =
        keyManager.getOrCreateCredentials().certificate

    override fun getDeviceName(): String = "FCM Zero"

    @Synchronized
    fun pairDevice(host: String, port: Int, pairingCode: String) {
        val paired = pair(host, port, pairingCode)
        check(paired) { "Wireless ADB pairing returned false" }
    }

    @Synchronized
    fun connectDevice(host: String, port: Int) {
        safeDisconnect()
        val ok = connect(host, port)
        check(ok) { "Failed to establish ADB connection to $host:$port" }
    }

    @Synchronized
    fun runShellCommand(command: String): AdbShellResult {
        return runCatching {
            openStream("shell:$command").use { stream ->
                val input = stream.openInputStream()
                val out = ByteArrayOutputStream()
                val buffer = ByteArray(4096)
                while (true) {
                    val read = input.read(buffer)
                    if (read == -1) break
                    out.write(buffer, 0, read)
                }
                AdbShellResult(
                    command = command,
                    output = out.toString(StandardCharsets.UTF_8.name()).trim(),
                    success = true
                )
            }
        }.getOrElse { err ->
            AdbShellResult(
                command = command,
                output = err.message ?: "ADB shell execution failed",
                success = false
            )
        }
    }

    @Synchronized
    fun safeDisconnect() {
        runCatching {
            if (isConnected) {
                disconnect()
            }
        }
    }

    companion object {
        @Volatile
        private var instance: FcmZeroAdbConnectionManager? = null

        fun getInstance(context: Context): FcmZeroAdbConnectionManager =
            instance ?: synchronized(this) {
                instance ?: FcmZeroAdbConnectionManager(context).also { instance = it }
            }
    }
}
