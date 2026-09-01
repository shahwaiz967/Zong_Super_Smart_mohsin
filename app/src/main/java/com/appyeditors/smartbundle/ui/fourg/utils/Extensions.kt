package com.appyeditors.smartbundle.ui.fourg.utils

import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

fun Int.signalStrength(): Int {
    return if (this >= -50) {
        95
    } else if (this >= -70) {
        70
    } else if (this >= -80) {
        40
    } else if (this >= -100) {
        20
    } else {
        10
    }
}

val Int.isAdAvailable get() = this!=404

fun AppCompatActivity.edgeToEdge(){
    enableEdgeToEdge(
        statusBarStyle = SystemBarStyle.light(
            Color.TRANSPARENT,
            Color.TRANSPARENT
        ), navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
    )
}