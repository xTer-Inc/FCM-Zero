package com.example.adb

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.net.Inet4Address
import java.util.concurrent.Executors

data class AdbEndpoint(
    val serviceName: String,
    val host: String,
    val port: Int
)

data class NsdDiscoveryState(
    val isScanning: Boolean = false,
    val pairingEndpoint: AdbEndpoint? = null,
    val connectEndpoint: AdbEndpoint? = null,
    val error: String? = null
)

class AdbNsdDiscovery(private val context: Context) {

    companion object {
        const val SERVICE_PAIRING = "_adb-tls-pairing._tcp."
        const val SERVICE_CONNECT = "_adb-tls-connect._tcp."
    }

    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager
    private val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
    private var multicastLock: WifiManager.MulticastLock? = null
    private val callbackExecutor = Executors.newSingleThreadExecutor()

    private val _state = MutableStateFlow(NsdDiscoveryState())
    val state: StateFlow<NsdDiscoveryState> = _state.asStateFlow()

    private var pairingListener: NsdManager.DiscoveryListener? = null
    private var connectListener: NsdManager.DiscoveryListener? = null

    fun startDiscovery() {
        if (_state.value.isScanning) return
        _state.update { it.copy(isScanning = true, error = null) }

        callbackExecutor.execute {
            runCatching {
                multicastLock = wifiManager?.createMulticastLock("fcmzero_adb_mdns")?.apply {
                    setReferenceCounted(false)
                    acquire()
                }
            }

            pairingListener = createDiscoveryListener(isPairing = true)
            connectListener = createDiscoveryListener(isPairing = false)

            runCatching {
                nsdManager.discoverServices(SERVICE_PAIRING, NsdManager.PROTOCOL_DNS_SD, pairingListener)
                nsdManager.discoverServices(SERVICE_CONNECT, NsdManager.PROTOCOL_DNS_SD, connectListener)
            }.onFailure { err ->
                _state.update { it.copy(isScanning = false, error = err.message) }
            }
        }
    }

    fun stopDiscovery() {
        callbackExecutor.execute {
            pairingListener?.let { listener ->
                runCatching { nsdManager.stopServiceDiscovery(listener) }
            }
            connectListener?.let { listener ->
                runCatching { nsdManager.stopServiceDiscovery(listener) }
            }
            pairingListener = null
            connectListener = null

            runCatching {
                if (multicastLock?.isHeld == true) {
                    multicastLock?.release()
                }
            }
            multicastLock = null
            _state.update { it.copy(isScanning = false) }
        }
    }

    private fun createDiscoveryListener(isPairing: Boolean): NsdManager.DiscoveryListener {
        return object : NsdManager.DiscoveryListener {
            override fun onDiscoveryStarted(regType: String) = Unit

            override fun onServiceFound(serviceInfo: NsdServiceInfo) {
                resolveServiceCompat(serviceInfo, isPairing)
            }

            override fun onServiceLost(serviceInfo: NsdServiceInfo) {
                _state.update { current ->
                    if (isPairing && current.pairingEndpoint?.serviceName == serviceInfo.serviceName) {
                        current.copy(pairingEndpoint = null)
                    } else if (!isPairing && current.connectEndpoint?.serviceName == serviceInfo.serviceName) {
                        current.copy(connectEndpoint = null)
                    } else {
                        current
                    }
                }
            }

            override fun onDiscoveryStopped(serviceType: String) = Unit

            override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
                _state.update { it.copy(error = "mDNS start failed ($errorCode)") }
            }

            override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) = Unit
        }
    }

    @Suppress("DEPRECATION")
    private fun resolveServiceCompat(serviceInfo: NsdServiceInfo, isPairing: Boolean) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            runCatching {
                nsdManager.registerServiceInfoCallback(
                    serviceInfo,
                    callbackExecutor,
                    object : NsdManager.ServiceInfoCallback {
                        override fun onServiceInfoCallbackRegistrationFailed(errorCode: Int) = Unit
                        override fun onServiceUpdated(updatedInfo: NsdServiceInfo) {
                            val host = updatedInfo.hostAddresses.firstOrNull { it is Inet4Address }?.hostAddress
                                ?: updatedInfo.hostAddresses.firstOrNull()?.hostAddress
                            if (!host.isNullOrBlank() && updatedInfo.port > 0) {
                                publishEndpoint(isPairing, AdbEndpoint(updatedInfo.serviceName, host, updatedInfo.port))
                                runCatching { nsdManager.unregisterServiceInfoCallback(this) }
                            }
                        }

                        override fun onServiceLost() = Unit
                        override fun onServiceInfoCallbackUnregistered() = Unit
                    }
                )
            }
        } else {
            runCatching {
                nsdManager.resolveService(serviceInfo, object : NsdManager.ResolveListener {
                    override fun onResolveFailed(si: NsdServiceInfo?, errorCode: Int) = Unit
                    override fun onServiceResolved(resolved: NsdServiceInfo) {
                        val host = resolved.host?.hostAddress ?: return
                        if (resolved.port > 0) {
                            publishEndpoint(isPairing, AdbEndpoint(resolved.serviceName, host, resolved.port))
                        }
                    }
                })
            }
        }
    }

    private fun publishEndpoint(isPairing: Boolean, endpoint: AdbEndpoint) {
        _state.update { current ->
            if (isPairing) {
                current.copy(pairingEndpoint = endpoint, error = null)
            } else {
                current.copy(connectEndpoint = endpoint, error = null)
            }
        }
    }
}
