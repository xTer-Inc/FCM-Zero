package com.example.system

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Resources
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import kotlin.coroutines.resume

object VietnamRegionDetector {

    private const val PREFS_NAME = "fcm_zero_region_cache"
    private const val KEY_IP_COUNTRY = "ip_country_code"
    private const val IP_COUNTRY_ENDPOINT = "https://ipapi.co/country/"

    fun isVietnamLocale(): Boolean {
        val candidates = mutableListOf<Locale>()
        candidates.add(Locale.getDefault())
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            val localeList = Resources.getSystem().configuration.locales
            for (i in 0 until localeList.size()) {
                localeList.get(i)?.let { candidates.add(it) }
            }
        } else {
            @Suppress("DEPRECATION")
            Resources.getSystem().configuration.locale?.let { candidates.add(it) }
        }
        return isAnyLocaleVietnam(candidates)
    }

    internal fun isAnyLocaleVietnam(locales: Iterable<Locale>): Boolean {
        return locales.any { loc ->
            val tag = loc.toLanguageTag().lowercase(Locale.ROOT)
            val country = loc.country.uppercase(Locale.ROOT)
            val language = loc.language.lowercase(Locale.ROOT)
            country == "VN" || language == "vi" || tag == "vi-vn" || tag.endsWith("-vn")
        }
    }

    fun isVietnamTelephony(context: Context): Boolean = runCatching {
        val tm = context.getSystemService(Context.TELEPHONY_SERVICE) as? TelephonyManager ?: return false
        isCountryCodeVietnam(tm.simCountryIso) || isCountryCodeVietnam(tm.networkCountryIso)
    }.getOrDefault(false)

    internal fun isCountryCodeVietnam(code: String?): Boolean =
        code?.trim()?.equals("VN", ignoreCase = true) == true

    fun getCachedIpCountry(context: Context): String? = runCatching {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_IP_COUNTRY, null)
    }.getOrNull()

    fun detectFastSync(context: Context): Boolean {
        return isVietnamLocale() ||
            isVietnamTelephony(context) ||
            isCountryCodeVietnam(getCachedIpCountry(context))
    }

    suspend fun detectFullAsync(context: Context): Boolean = withContext(Dispatchers.IO) {
        if (isVietnamLocale() || isVietnamTelephony(context)) {
            return@withContext true
        }

        val ipCountry = fetchAndCacheIpCountry(context)
        if (isCountryCodeVietnam(ipCountry)) {
            return@withContext true
        }

        if (isVietnamPassiveLocation(context)) {
            return@withContext true
        }

        false
    }

    private fun fetchAndCacheIpCountry(context: Context): String? {
        val freshCode = runCatching {
            val connection = (URL(IP_COUNTRY_ENDPOINT).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 4000
                readTimeout = 4000
                setRequestProperty("User-Agent", "FCM-Zero/1.3.0")
            }
            try {
                if (connection.responseCode in 200..299) {
                    val body = connection.inputStream.bufferedReader().use { it.readText() }.trim()
                    if (body.length == 2 && body.all { it.isLetter() }) {
                        body.uppercase(Locale.ROOT)
                    } else {
                        null
                    }
                } else {
                    null
                }
            } finally {
                connection.disconnect()
            }
        }.getOrNull()

        if (freshCode != null) {
            runCatching {
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putString(KEY_IP_COUNTRY, freshCode)
                    .apply()
            }
            return freshCode
        }
        return getCachedIpCountry(context)
    }

    @SuppressLint("MissingPermission")
    private suspend fun isVietnamPassiveLocation(context: Context): Boolean {
        val hasCoarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val hasFine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasCoarse && !hasFine) return false

        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return false

        val providers = buildList {
            add(LocationManager.PASSIVE_PROVIDER)
            if (hasCoarse) add(LocationManager.NETWORK_PROVIDER)
            if (hasFine) add(LocationManager.GPS_PROVIDER)
        }

        val latestLocation: Location = providers
            .mapNotNull { provider ->
                runCatching { locationManager.getLastKnownLocation(provider) }.getOrNull()
            }
            .maxByOrNull { it.time }
            ?: return false

        if (!Geocoder.isPresent()) return false
        val geocoder = Geocoder(context, Locale.US)

        val addresses: List<Address>? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            withTimeoutOrNull(3000L) {
                suspendCancellableCoroutine { cont ->
                    runCatching {
                        geocoder.getFromLocation(
                            latestLocation.latitude,
                            latestLocation.longitude,
                            1
                        ) { result ->
                            if (cont.isActive) cont.resume(result)
                        }
                    }.onFailure {
                        if (cont.isActive) cont.resume(null)
                    }
                }
            }
        } else {
            @Suppress("DEPRECATION")
            runCatching {
                geocoder.getFromLocation(latestLocation.latitude, latestLocation.longitude, 1)
            }.getOrNull()
        }

        val countryCode = addresses?.firstOrNull()?.countryCode
        return isCountryCodeVietnam(countryCode)
    }
}
