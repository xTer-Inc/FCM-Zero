package com.example.adb

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ParsedPairingReply(
    val host: String,
    val port: Int,
    val code: String
)

object AdbDiscoveryCoordinator {

    @Volatile
    private var discoveryInstance: AdbNsdDiscovery? = null

    @Volatile
    var latestDiscoveredHost: String? = null
        private set

    @Volatile
    var latestDiscoveredPort: Int? = null
        private set

    private val _sharedState = MutableStateFlow(NsdDiscoveryState())
    val state: StateFlow<NsdDiscoveryState> = _sharedState.asStateFlow()

    private val _pendingFixSummary = MutableStateFlow<FixExecutionSummary?>(null)
    val pendingFixSummary: StateFlow<FixExecutionSummary?> = _pendingFixSummary.asStateFlow()

    @Synchronized
    fun getOrCreate(context: Context): AdbNsdDiscovery {
        discoveryInstance?.let { return it }
        return AdbNsdDiscovery(context.applicationContext).also { created ->
            discoveryInstance = created
        }
    }

    fun startDiscovery(context: Context): AdbNsdDiscovery {
        val instance = getOrCreate(context)
        instance.startDiscovery()
        return instance
    }

    fun updateStateSnapshot(newState: NsdDiscoveryState) {
        _sharedState.value = newState
        val pairing = newState.pairingEndpoint
        latestDiscoveredHost = pairing?.host
        latestDiscoveredPort = pairing?.port
    }

    fun publishFixSummary(summary: FixExecutionSummary) {
        _pendingFixSummary.value = summary
    }

    fun consumeFixSummary() {
        _pendingFixSummary.value = null
    }

    fun latestState(): NsdDiscoveryState =
        discoveryInstance?.state?.value ?: _sharedState.value

    fun parsePairingReplyInput(
        rawInput: String,
        fallbackHost: String = "127.0.0.1",
        fallbackPort: Int? = null
    ): ParsedPairingReply? {
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty()) return null

        // Support "port code", "port:code", "host:port code", or just "code" (6 digits)
        val tokens = trimmed.split(Regex("[\\s:]+")).filter { it.isNotEmpty() }
        return when {
            tokens.size == 1 -> {
                val code = tokens[0]
                if (code.length == 6 && code.all { it.isDigit() } && fallbackPort != null && fallbackPort > 0) {
                    ParsedPairingReply(host = fallbackHost, port = fallbackPort, code = code)
                } else {
                    null
                }
            }
            tokens.size == 2 -> {
                val port = tokens[0].toIntOrNull() ?: return null
                val code = tokens[1]
                if (port in 1..65535 && code.length == 6 && code.all { it.isDigit() }) {
                    ParsedPairingReply(host = fallbackHost, port = port, code = code)
                } else {
                    null
                }
            }
            tokens.size >= 3 -> {
                val host = tokens[0]
                val port = tokens[1].toIntOrNull() ?: return null
                val code = tokens[2]
                if (port in 1..65535 && code.length == 6 && code.all { it.isDigit() }) {
                    ParsedPairingReply(host = host, port = port, code = code)
                } else {
                    null
                }
            }
            else -> null
        }
    }
}
