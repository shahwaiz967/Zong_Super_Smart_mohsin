package com.appyeditors.smartbundle.ui.fourg.utils

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.wifi.ScanResult
import android.net.wifi.WifiManager
import androidx.core.content.ContextCompat

class WifiEnableBroadCast(val onWifiStateChange: OnWifiStateChange) : BroadcastReceiver() {


    override fun onReceive(p0: Context?, p1: Intent?) {
        val action = p1?.action
        action?.let { incomingAction ->
            when (incomingAction) {
                WifiManager.SCAN_RESULTS_AVAILABLE_ACTION -> {
                    p0?.let { context ->
                        val wifiManager =
                            context.getSystemService(Context.WIFI_SERVICE) as WifiManager
                        if (ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_FINE_LOCATION
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            onWifiStateChange.onDevicesFound(wifiManager.scanResults)
                        }
                    }

                }

                else -> {
                    when (p1.getIntExtra(
                        WifiManager.EXTRA_WIFI_STATE,
                        WifiManager.WIFI_STATE_UNKNOWN
                    )) {
                        WifiManager.WIFI_STATE_ENABLED -> onWifiStateChange.onEnable()
                        WifiManager.WIFI_STATE_DISABLED -> onWifiStateChange.onDisable()
                        WifiManager.WIFI_STATE_ENABLING -> onWifiStateChange.onEnabling()
                        WifiManager.WIFI_STATE_DISABLING -> onWifiStateChange.onDisabling()
                        else -> {//Do Nothing}
                        }
                    }
                }
            }

        }
    }

    interface OnWifiStateChange {
        fun onEnable()
        fun onDisable()
        fun onEnabling()
        fun onDisabling()
        fun onDevicesFound(scanResults: List<ScanResult>)
    }
}