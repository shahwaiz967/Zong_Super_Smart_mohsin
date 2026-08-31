package com.appyeditors.smartbundle.ui.fourg.utils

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