package com.appyeditors.smartbundle.ui.fourg.utils

import android.net.wifi.ScanResult

data class WifiDataClass(val scanResult: ScanResult) {
    var isConnected: Boolean = false
}