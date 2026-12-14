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
import java.util.ArrayDeque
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

    private val activeServiceCallbacks = mutableListOf<NsdManager.ServiceInfoCallback>()
    private val resolveQueue = ArrayDeque<Pair<NsdServiceInfo, Boolean>>()
    private var isResolvingLegacy = false

    fun startDiscovery() {
        if (_state.value.isScanning) return
        _state.update { it.copy(isScanning = true, error = null) }
        AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)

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
                AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)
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

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                activeServiceCallbacks.forEach { cb ->
                    runCatching { nsdManager.unregisterServiceInfoCallback(cb) }
                }
                activeServiceCallbacks.clear()
            }
            resolveQueue.clear()
            isResolvingLegacy = false

            runCatching {
                if (multicastLock?.isHeld == true) {
                    multicastLock?.release()
                }
            }
            multicastLock = null
            _state.update { it.copy(isScanning = false) }
            AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)
        }
    }

    private fun createDiscoveryListener(isPairing: Boolean): NsdManager.DiscoveryListener {
        return object : NsdManager.DiscoveryListener {
            override fun onDiscoveryStarted(regType: String) = Unit

            override fun onServiceFound(serviceInfo: NsdServiceInfo) {
                resolveServiceCompat(serviceInfo, isPairing)
            }

            override fun onServiceLost(serviceInfo: NsdServiceInfo) {
                clearLostEndpoint(isPairing, serviceInfo.serviceName)
            }

            override fun onDiscoveryStopped(serviceType: String) = Unit

            override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
                _state.update { it.copy(error = "mDNS start failed ($errorCode)") }
                AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)
            }

            override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) = Unit
        }
    }

    @Suppress("DEPRECATION")
    private fun resolveServiceCompat(serviceInfo: NsdServiceInfo, isPairing: Boolean) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            callbackExecutor.execute {
                val callback = object : NsdManager.ServiceInfoCallback {
                    override fun onServiceInfoCallbackRegistrationFailed(errorCode: Int) {
                        activeServiceCallbacks.remove(this)
                    }

                    override fun onServiceUpdated(updatedInfo: NsdServiceInfo) {
                        val host = updatedInfo.hostAddresses.firstOrNull { it is Inet4Address }?.hostAddress
                            ?: updatedInfo.hostAddresses.firstOrNull()?.hostAddress
                        if (!host.isNullOrBlank() && updatedInfo.port > 0) {
                            publishEndpoint(
                                isPairing = isPairing,
                                endpoint = AdbEndpoint(updatedInfo.serviceName, host, updatedInfo.port)
                            )
                        }
                    }

                    override fun onServiceLost() {
                        clearLostEndpoint(isPairing, serviceInfo.serviceName)
                        activeServiceCallbacks.remove(this)
                        runCatching { nsdManager.unregisterServiceInfoCallback(this) }
                    }

                    override fun onServiceInfoCallbackUnregistered() {
                        activeServiceCallbacks.remove(this)
                    }
                }
                activeServiceCallbacks.add(callback)
                runCatching {
                    nsdManager.registerServiceInfoCallback(serviceInfo, callbackExecutor, callback)
                }.onFailure {
                    activeServiceCallbacks.remove(callback)
                }
            }
        } else {
            callbackExecutor.execute {
                resolveQueue.addLast(serviceInfo to isPairing)
                pumpLegacyResolveQueue()
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun pumpLegacyResolveQueue() {
        if (isResolvingLegacy) return
        val next = resolveQueue.pollFirst() ?: return
        isResolvingLegacy = true
        val (serviceInfo, isPairing) = next
        runCatching {
            nsdManager.resolveService(serviceInfo, object : NsdManager.ResolveListener {
                override fun onResolveFailed(si: NsdServiceInfo?, errorCode: Int) {
                    callbackExecutor.execute {
                        isResolvingLegacy = false
                        pumpLegacyResolveQueue()
                    }
                }

                override fun onServiceResolved(resolved: NsdServiceInfo) {
                    val host = resolved.host?.hostAddress
                    if (!host.isNullOrBlank() && resolved.port > 0) {
                        publishEndpoint(
                            isPairing = isPairing,
                            endpoint = AdbEndpoint(resolved.serviceName, host, resolved.port)
                        )
                    }
                    callbackExecutor.execute {
                        isResolvingLegacy = false
                        pumpLegacyResolveQueue()
                    }
                }
            })
        }.onFailure {
            isResolvingLegacy = false
            pumpLegacyResolveQueue()
        }
    }

    private fun publishEndpoint(isPairing: Boolean, endpoint: AdbEndpoint) {
        _state.update { current ->
            if (isPairing) {
                // Always overwrite with the newest resolved pairing endpoint & port
                current.copy(pairingEndpoint = endpoint, error = null)
            } else {
                current.copy(connectEndpoint = endpoint, error = null)
            }
        }
        AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)
    }

    private fun clearLostEndpoint(isPairing: Boolean, lostServiceName: String) {
        _state.update { current ->
            if (isPairing) {
                val activeName = current.pairingEndpoint?.serviceName
                if (activeName == null || lostServiceName.isBlank() || activeName == lostServiceName) {
                    current.copy(pairingEndpoint = null)
                } else {
                    current
                }
            } else {
                val activeName = current.connectEndpoint?.serviceName
                if (activeName == null || lostServiceName.isBlank() || activeName == lostServiceName) {
                    current.copy(connectEndpoint = null)
                } else {
                    current
                }
            }
        }
        AdbDiscoveryCoordinator.updateStateSnapshot(_state.value)
    }
}
