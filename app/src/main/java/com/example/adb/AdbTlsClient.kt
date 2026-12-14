package com.example.adb

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.net.InetSocketAddress
import java.nio.ByteBuffer
import java.nio.ByteOrder
import javax.net.ssl.SSLSocket

data class AdbShellResult(
    val command: String,
    val output: String,
    val success: Boolean
)

data class FixStepProgress(
    val stepIndex: Int,
    val totalSteps: Int,
    val currentLabel: String,
    val logs: List<String> = emptyList()
)

data class FixExecutionSummary(
    val grantedPackages: List<String>,
    val logs: List<String>,
    val writeSecureSettingsGranted: Boolean,
    val wirelessAdbDisabledByShell: Boolean,
    val error: String? = null
)

class AdbTlsClient(private val keyManager: AdbKeyManager) {

    companion object {
        private const val A_CNXN = 0x4e584e43
        private const val A_AUTH = 0x48545541
        private const val A_OPEN = 0x4e45504f
        private const val A_OKAY = 0x59414b4f
        private const val A_CLSE = 0x45534c43
        private const val A_WRTE = 0x45545257

        private const val A_VERSION = 0x01000001
        private const val MAX_PAYLOAD = 256 * 1024

        private const val AUTH_TOKEN = 1
        private const val AUTH_SIGNATURE = 2
        private const val AUTH_RSAPUBLICKEY = 3

        private const val APP_PACKAGE = "com.xter.fcmzero"
        private const val GMS_PACKAGE = "com.google.android.gms"
        private const val VENDING_PACKAGE = "com.android.vending"
    }

    private data class AdbMessage(
        val command: Int,
        val arg0: Int,
        val arg1: Int,
        val data: ByteArray
    )

    private var socket: SSLSocket? = null
    private var input: DataInputStream? = null
    private var output: DataOutputStream? = null
    private var nextLocalId = 1

    suspend fun connect(host: String, port: Int): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            close()
            val sslContext = keyManager.createSslContext()
            val tlsSocket = (sslContext.socketFactory.createSocket() as SSLSocket).apply {
                soTimeout = 15_000
                connect(InetSocketAddress(host, port), 10_000)
                startHandshake()
            }
            socket = tlsSocket
            input = DataInputStream(tlsSocket.inputStream)
            output = DataOutputStream(tlsSocket.outputStream)

            sendMessage(A_CNXN, A_VERSION, MAX_PAYLOAD, "host::\u0000".toByteArray(Charsets.UTF_8))

            var sentSignature = false
            while (true) {
                val msg = readMessage()
                when (msg.command) {
                    A_CNXN -> return@runCatching
                    A_AUTH -> {
                        if (msg.arg0 == AUTH_TOKEN) {
                            if (!sentSignature) {
                                sentSignature = true
                                val sig = keyManager.signAuthToken(msg.data)
                                sendMessage(A_AUTH, AUTH_SIGNATURE, 0, sig)
                            } else {
                                val pubBytes = (keyManager.getOrCreateCredentials().adbPublicKeyString + "\u0000")
                                    .toByteArray(Charsets.UTF_8)
                                sendMessage(A_AUTH, AUTH_RSAPUBLICKEY, 0, pubBytes)
                            }
                        } else {
                            error("Unexpected ADB AUTH type: ${msg.arg0}")
                        }
                    }
                    else -> error("Unexpected ADB handshake command: 0x${msg.command.toString(16)}")
                }
            }
        }
    }

    suspend fun executeShell(command: String): AdbShellResult = withContext(Dispatchers.IO) {
        runCatching {
            val localId = nextLocalId++
            sendMessage(A_OPEN, localId, 0, "shell:$command\u0000".toByteArray(Charsets.UTF_8))

            var remoteId = 0
            val outBuffer = ByteArrayOutputStream()

            while (true) {
                val msg = readMessage()
                if (msg.arg1 != localId && msg.command != A_CNXN) continue
                when (msg.command) {
                    A_OKAY -> {
                        if (remoteId == 0) remoteId = msg.arg0
                    }
                    A_WRTE -> {
                        if (msg.data.isNotEmpty()) {
                            outBuffer.write(msg.data)
                        }
                        val ackRemote = if (remoteId != 0) remoteId else msg.arg0
                        sendMessage(A_OKAY, localId, ackRemote, ByteArray(0))
                    }
                    A_CLSE -> {
                        val closeRemote = if (remoteId != 0) remoteId else msg.arg0
                        sendMessage(A_CLSE, localId, closeRemote, ByteArray(0))
                        break
                    }
                }
            }
            AdbShellResult(command, outBuffer.toString("UTF-8").trim(), true)
        }.getOrElse { err ->
            AdbShellResult(command, err.message ?: "Shell execution error", false)
        }
    }

    suspend fun applyFullFixAndSecureDevice(
        host: String,
        port: Int,
        selectedPackages: List<String>,
        onProgress: (FixStepProgress) -> Unit
    ): FixExecutionSummary = withContext(Dispatchers.IO) {
        val allPackages = (listOf(APP_PACKAGE, GMS_PACKAGE, VENDING_PACKAGE) + selectedPackages)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()

        val logs = mutableListOf<String>()
        var writeSecureGranted = false
        var wirelessDisabled = false

        val totalSteps = 3 + allPackages.size + 1
        var stepCounter = 0

        try {
            onProgress(FixStepProgress(++stepCounter, totalSteps, "Connecting TLS ADB $host:$port", logs.toList()))
            connect(host, port).getOrThrow()
            logs += "Connected to $host:$port over TLS"

            val joinedPackages = allPackages.joinToString(",")
            onProgress(FixStepProgress(++stepCounter, totalSteps, "Applying millet_no_restrict whitelist", logs.toList()))
            val gRes = executeShell("settings put global millet_no_restrict $joinedPackages")
            val sRes = executeShell("settings put system millet_no_restrict $joinedPackages")
            logs += "millet_no_restrict (global/system): ${if (gRes.success && sRes.success) "OK" else "WARN"}"

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Granting WRITE_SECURE_SETTINGS to FCM Zero", logs.toList()))
            val secureRes = executeShell("pm grant $APP_PACKAGE android.permission.WRITE_SECURE_SETTINGS")
            writeSecureGranted = secureRes.success && !secureRes.output.contains("Exception", ignoreCase = true)
            logs += "pm grant WRITE_SECURE_SETTINGS: ${if (writeSecureGranted) "GRANTED" else secureRes.output}"

            for (pkg in allPackages) {
                onProgress(FixStepProgress(++stepCounter, totalSteps, "Configuring $pkg", logs.toList()))
                val cmdBatch = buildString {
                    append("dumpsys deviceidle whitelist +$pkg; ")
                    append("cmd appops set $pkg RUN_IN_BACKGROUND allow; ")
                    append("cmd appops set $pkg RUN_ANY_IN_BACKGROUND allow; ")
                    append("cmd appops set $pkg AUTO_START allow; ")
                    append("cmd appops set $pkg POST_NOTIFICATION allow; ")
                    append("pm grant $pkg android.permission.POST_NOTIFICATIONS 2>/dev/null; ")
                    append("cmd activity set-inactive $pkg false; ")
                    append("am set-standby-bucket $pkg active")
                }
                val pkgRes = executeShell(cmdBatch)
                logs += "$pkg -> ${if (pkgRes.success) "Whitelisted & Active" else pkgRes.output}"
            }

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Disabling Wireless ADB for Banking/VNeID safety", logs.toList()))
            val wifiOff = executeShell("settings put global adb_wifi_enabled 0")
            val adbOff = executeShell("settings put global adb_enabled 0")
            wirelessDisabled = wifiOff.success || adbOff.success
            logs += "Security cleanup: adb_wifi_enabled=0, adb_enabled=0 sent"

            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled
            )
        } catch (t: Throwable) {
            logs += "Error: ${t.message}"
            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled,
                error = t.message ?: "Connection failed"
            )
        } finally {
            close()
        }
    }

    fun close() {
        runCatching { input?.close() }
        runCatching { output?.close() }
        runCatching { socket?.close() }
        input = null
        output = null
        socket = null
    }

    private fun sendMessage(command: Int, arg0: Int, arg1: Int, data: ByteArray) {
        val out = output ?: error("ADB socket not connected")
        val header = ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN)
        header.putInt(command)
        header.putInt(arg0)
        header.putInt(arg1)
        header.putInt(data.size)
        header.putInt(crc32(data))
        header.putInt(command xor -1)
        synchronized(this) {
            out.write(header.array())
            if (data.isNotEmpty()) {
                out.write(data)
            }
            out.flush()
        }
    }

    private fun readMessage(): AdbMessage {
        val inp = input ?: error("ADB socket not connected")
        val headerBytes = ByteArray(24)
        inp.readFully(headerBytes)
        val header = ByteBuffer.wrap(headerBytes).order(ByteOrder.LITTLE_ENDIAN)
        val command = header.int
        val arg0 = header.int
        val arg1 = header.int
        val length = header.int
        header.int // crc
        header.int // magic
        require(length in 0..MAX_PAYLOAD) { "Invalid ADB payload length: $length" }
        val data = ByteArray(length)
        if (length > 0) {
            inp.readFully(data)
        }
        return AdbMessage(command, arg0, arg1, data)
    }

    private fun crc32(data: ByteArray): Int {
        var sum = 0
        for (b in data) {
            sum += (b.toInt() and 0xFF)
        }
        return sum
    }
}
