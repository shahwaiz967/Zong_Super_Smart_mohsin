package com.appyeditors.smartbundle.ui.devicecodes.dataholder

import com.appyeditors.smartbundle.ui.devicecodes.model.Brand
import com.appyeditors.smartbundle.ui.devicecodes.model.CodeDetail

object BrandData {

    val brands = listOf(
        Brand(
            "Samsung", listOf(
                CodeDetail("*#1234#", "Check software version"),
                CodeDetail("*#12580*369#", "Software and hardware info"),
                CodeDetail("*#0228#", "Battery status (ADC RSSI reading)"),
                CodeDetail("*#0011#", "Service mode"),
                CodeDetail("*#0283#", "Loopback test"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#03#", "NAND flash serial"),
                CodeDetail("*#0808#", "USB settings"),
                CodeDetail("*#9090#", "Diagnostic configuration"),
                CodeDetail("*#7284#", "USB I2C mode"),
                CodeDetail("*#34971539#", "Camera firmware"),
                CodeDetail("*#1111#", "FTA software version"),
                CodeDetail("*#0*#", "General test mode")
            )
        ),
        Brand(
            "HTC", listOf(
                CodeDetail("*#*#3424#*#*", "Test menu"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#8255#*#*", "GTalk service monitor"),
                CodeDetail("##3424#", "Debug test menu"),
                CodeDetail("##3282#", "EPST"),
                CodeDetail("##8626337#", "VOCODER"),
                CodeDetail("##33284#", "Field test"),
                CodeDetail("##786#", "Reset"),
                CodeDetail("##7738#", "Protocol revision")
            )
        ),
        Brand(
            "Motorola", listOf(
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0289#*#*", "Sound test"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC address"),
                CodeDetail("*#*#7780#*#*", "Factory reset"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("*#000000#", "Unknown"),
                CodeDetail("###337*07#", "ECO mode")
            )
        ),
        Brand(
            "Redmi", listOf(
                CodeDetail("*#06#", "Know IMEI Number"),
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#0228#", "Battery status"),
                CodeDetail("*#*#225#*#*", "Calendar info"),
                CodeDetail("*#*#426#*#*", "Google Play Services"),
                CodeDetail("*#07#", "SAR info"),
                CodeDetail("*#0*#", "Hardware test"),
                CodeDetail("*#*#289#*#*", "Audio test"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC address"),
                CodeDetail("*#*#273283*255*663282*#*#*", "Backup all data"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("###337*07#", "ECO mode")
            )
        ),
        Brand(
            "Sony", listOf(
                CodeDetail("*#*#1472365#*#*", "Quick GPS test"),
                CodeDetail("*#*#1575#*#*", "Full GPS test"),
                CodeDetail("*#*#0*#*#*", "LCD display test"),
                CodeDetail("*#*#0842#*#*", "Vibration & backlight test"),
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0588#*#*", "Proximity sensor test"),
                CodeDetail("*#*#7262626#*#*", "Field test"),
                CodeDetail("*#*#232339#*#*", "WLAN test"),
                CodeDetail("*#*#526#*#*", "Wireless LAN test"),
                CodeDetail("*#*#0289#*#*", "Audio test"),
                CodeDetail("*#*#0673#*#*", "Speaker test"),
                CodeDetail("*#*#232331#*#*", "Bluetooth test"),
                CodeDetail("*#*#0283#*#*", "Packet loopback test")
            )
        ),
        Brand(
            "Vivo", listOf(
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#07#", "SAR value"),
                CodeDetail("*#0228#", "Battery status"),
                CodeDetail("*#*#225#*#*", "Calendar info"),
                CodeDetail("*#*#426#*#*", "Google Play Services"),
                CodeDetail("*#*#8255#*#*", "GTalk service monitor"),
                CodeDetail("*#*#8351#*#*", "Enable voice dialing log"),
                CodeDetail("*#*#8350#*#*", "Disable voice dialing log"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("*#*#759#*#*", "Debug UI"),
                CodeDetail("*#*#7594#*#*", "Power button behavior"),
                CodeDetail("*#0808#", "USB settings"),
                CodeDetail("*#9090#", "Diagnostic config"),
                CodeDetail("*#7284#", "USB mode"),
                CodeDetail("*#34971539#", "Camera firmware")
            )
        ),
        Brand(
            "Nokia", listOf(
                CodeDetail("*#0000#", "Software version"),
                CodeDetail("*#999#", "Software version (alt)"),
                CodeDetail("*#7780#", "Reset settings"),
                CodeDetail("*#7370#", "Hard reset"),
                CodeDetail("*#62209526#", "Hard reset (alt)"),
                CodeDetail("*#92702689#", "Life timer"),
                CodeDetail("*#746025625#", "SIM clock stop"),
                CodeDetail("*#67705646#", "Clear logo"),
                CodeDetail("*#2820#", "Bluetooth MAC"),
                CodeDetail("##634#", "Diagnostics")
            )
        ),
        Brand(
            "Oppo", listOf(
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0289#*#*", "Audio test"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#7780#*#*", "Reset"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("*#000000#", "Unknown"),
                CodeDetail("###337*07#", "ECO mode")
            )
        ),
        Brand(
            "LG", listOf(
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0289#*#*", "Audio test"),
                CodeDetail("*#*#4636#*#*", "Device info"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#7780#*#*", "Factory reset"),
                CodeDetail("*#*#64663#*#*", "QC test")
            )
        ),
        Brand(
            "Apple", listOf(
                CodeDetail("*#67#", "Call forwarding"),
                CodeDetail("*#33#", "Call barring"),
                CodeDetail("*#21#", "Forwarding status"),
                CodeDetail("*#61#", "Missed call forwarding"),
                CodeDetail("*#62#", "Forward when unreachable"),
                CodeDetail("*#5005*7672#", "SMS center"),
                CodeDetail("*331*", "Barring outgoing calls"),
                CodeDetail("*#43#", "Call waiting status"),
                CodeDetail("*43#", "Activate call waiting"),
                CodeDetail("#43#", "Deactivate call waiting"),
                CodeDetail("*646#", "Postpaid available time"),
                CodeDetail("*225#", "Bill balance"),
                CodeDetail("*777#", "Account balance"),
                CodeDetail("*3282#", "General info"),
                CodeDetail("*#06#", "IMEI code"),
                CodeDetail("*#31#", "Caller ID hiding")
            )
        ),
        Brand(
            "Asus", listOf(
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#07#", "SAR value"),
                CodeDetail("*#0228#", "Battery status"),
                CodeDetail("*#0*#", "LCD test"),
                CodeDetail("*#*#225#*#*", "Calendar info"),
                CodeDetail("*#*#426#*#*", "Google Play Services"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#1111#*#*", "Software version"),
                CodeDetail("*#*#2222#*#*", "Hardware version"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#*#232337#*#", "Bluetooth address"),
                CodeDetail("*#*#1234#*#*", "Firmware info"),
                CodeDetail("*#*#44336#*#*", "Build time"),
                CodeDetail("*#*#34971539#*#*", "Camera info")
            )
        ),
        Brand(
            "Huawei", listOf(
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0289#*#*", "Audio test"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#7780#*#*", "Reset"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("*#000000#", "Unknown"),
                CodeDetail("###337*07#", "ECO mode")
            )
        ),
        Brand(
            "Lenovo", listOf(
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#07#", "SAR value"),
                CodeDetail("*#0228#", "Battery status"),
                CodeDetail("*#0*#", "LCD test"),
                CodeDetail("*#*#225#*#*", "Calendar info"),
                CodeDetail("*#*#426#*#*", "Google Play Services"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#1111#*#*", "Software version"),
                CodeDetail("*#*#2222#*#*", "Hardware version"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#*#232337#*#", "Bluetooth address"),
                CodeDetail("*#*#1234#*#*", "Firmware info"),
                CodeDetail("*#*#44336#*#*", "Build time"),
                CodeDetail("*#*#34971539#*#*", "Camera info")
            )
        ),
        Brand(
            "OnePlus", listOf(
                CodeDetail("*#*#2664#*#*", "Touchscreen test"),
                CodeDetail("*#*#0289#*#*", "Audio test"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#7780#*#*", "Factory reset"),
                CodeDetail("*#*#64663#*#*", "QC test"),
                CodeDetail("*#000000#", "Unknown"),
                CodeDetail("###337*07#", "ECO mode")
            )
        ),
        Brand(
            "RealMe", listOf(
                CodeDetail("*#06#", "IMEI number"),
                CodeDetail("*#07#", "SAR value"),
                CodeDetail("*#0228#", "Battery status"),
                CodeDetail("*#*#225#*#*", "Calendar info"),
                CodeDetail("*#*#426#*#*", "Google Play Services"),
                CodeDetail("*#1234#", "Software version"),
                CodeDetail("*#*#4636#*#*", "Phone info"),
                CodeDetail("*#*#232338#*#*", "Wi-Fi MAC"),
                CodeDetail("*#*#1111#*#*", "Software version"),
                CodeDetail("*#*#2222#*#*", "Hardware version"),
                CodeDetail("*#*#3264#*#*", "RAM info"),
                CodeDetail("*#*#232337#*#*", "Bluetooth address"),
                CodeDetail("*#*#1234#*#*", "Firmware info"),
                CodeDetail("*#*#44336#*#*", "Build time"),
                CodeDetail("*#*#34971539#*#*", "Camera info")
            )
        )
    )

}