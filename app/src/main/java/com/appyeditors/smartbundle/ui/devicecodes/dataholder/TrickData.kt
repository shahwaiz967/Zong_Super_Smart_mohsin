package com.appyeditors.smartbundle.ui.devicecodes.dataholder

import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ui.devicecodes.model.Tip

object TrickData {
    val tips = listOf(
        Tip(
            1,
            "Recover files",
            "● You need to change the Android settings on the phone or tablet.\n\n •Go to: Settings &gt; Applications &gt; Development &gt; USB Debugging, and turn it on.\n • Connect your phone/tablet to your PC via a USB cable.\n • Then, on the device, pull down the status bar and select USB connected.A screen will appear in which you need to select the button which reads Connect storage to PC.\n • If you do not see this option, reconnect the USB cable and try again.Windows will load drivers for the device which may take a minute, after which, it will be detected as Removable memory with an assigned drive letter.\n • You can now launch Active@ File Recovery software. The storage media will be recognized as another drive on your system which you can scan for lost or deleted files.\n",
            R.drawable.ic_recover_file
        ),
        Tip(
            2,
            "Improve battery",
            "● Let your screen turn off sooner.\n\n ● Reduce screen brightness.\n\n ● Set the brightness to change automatically.\n\n ● Turn off keyboard sounds or vibrations.\n\n ● Restrict apps with high battery use.\n\n ● Turn on adaptive battery or battery optimization.\n\n ● Delete unused accounts.\n\n ● Don’t use live wallpaper.\n\n ● Don’t use dark wallpaper and theme.\n\n ● Turn off wifi when not in use.\n\n ● Turn off Location service\n\n • Settings - &gt; Location Services\n\n",
            R.drawable.ic_improve_battery
        ),
        Tip(
            3,
            "Take screenshot",
            " ● Swipe down twice from the top of your screen.\n\n ● Tap Screen record .\n\n ● You might need to swipe right to find it.\n\n ● If it&apos;s not there, tap Edit and drag Screen record to your Quick Settings.\n\n ● Choose what you want to record and tap Start. The recording begins after the countdown.\n\n ● To stop recording, swipe down from the top of the screen and tap the Screen recorder notification .\n\n ●Find screen recordings\n • Open your phone&apos;s Photos app .\n • Tap Library Movies.\n\n",
            R.drawable.ic_take_screen_shot
        ),
        Tip(
            4,
            "Deleted notification",
            "● Before you can begin using Android 11&apos;s Notification history, you need to turn it on.\n\n ● Open the Settings app and tap Apps and Notifications.\n • Tap Notifications.\n • Tap Notification history.\n • When you first come to this page, it should be empty except for the toggle at the top. Turn on Notification history by swiping the button to the right.\n\n ● How to see the notification history in your device\n • Open the Settings app, then tap Apps and Notifications.\n • Tap Notifications.\n\n                • Tap Notification History.\n\n\n     \n\n",
            R.drawable.ic_deleted_notification
        ),
        Tip(
            5,
            "Factory reset",
            "● Open up your settings.\n\n • Go to System &gt; Advanced &gt; Reset Options &gt; Erase All Data (Factory Reset) &gt; Reset Phone.\n\n •You may need to enter a password or PIN.\n\n •Finally, tap Erase Everything.\n\n",
            R.drawable.ic_fectory_reset
        ),
        Tip(
            6,
            "Record screen",
            " ● Swipe down twice from the top of your screen.\n\n ● Tap Screen record .\n\n ● You might need to swipe right to find it.\n\n ● If it&apos;s not there, tap Edit and drag Screen record to your Quick Settings.\n\n ● Choose what you want to record and tap Start. The recording begins after the countdown.\n\n ● To stop recording, swipe down from the top of the screen and tap the Screen recorder notification .\n\n ●Find screen recordings\n • Open your phone&apos;s Photos app .\n • Tap Library Movies.\n\n",
            R.drawable.ic_record_screen
        ),
        Tip(
            7,
            "Unlock/break pattern",
            "● Download and install AROMA file manager ZIP .\n\n ● Now go to your recovery and flash this ZIP file. You can find many tutorials online on how to flash a ZIP file.\n\n ● Once you flash it, recovery file will open.\n\n ● Now go to Menu -&gt; Settings -&gt; Automount all devices on startup.\n\n ● Exit the aroma file manager.\n\n ● Flash it again\n\n ● Now find the file named ‘gesture.key’ located in data/system\n\n ● It might be in sd-ext/system/ also. So try that folder too.\n\n ● Delete that file and reboot your phone.\n\n ● When your phone boots, you can see it is again asking for lock pattern.\n\n ● Just draw any pattern, and it will open.\n\n ● Then you can go to settings -&gt; security to set a new pattern lock.\n\n",
            R.drawable.ic_break_pattern
        ),
        Tip(
            8,
            "Wifi hotspot",
            "● Turn on your hotspot\n\n ● Swipe down from the top of the screen.\n\n ● Tap Hotspot .\n\n ● If you don’t find Hotspot , at the bottom left, tap Edit and drag Hotspot into your Quick Settings.\n\n ● Connect another device to your phone&apos;s hotspot.\n\n ● On the other device, open that device&apos;s list of Wi-Fi options.\n\n ● Pick your phone&apos;s hotspot name.\n\n ● Enter your phone&apos;s hotspot password.\n\n ● Click Connect.\n\n ● If you don&apos;t want your hotspot to require a password:\n • Swipe down from the top of the screen.\n • Touch and hold Hotspot .\n • Under Security, tap None.\n",
            R.drawable.ic_wifi_hotspot
        ),
        Tip(
            9,
            "Magnifier",
            "● You can zoom or magnify to see your Android device&apos;s screen better.\n\n • Step 1: Turn on magnification\n • Open your device&apos;s Settings app .\n • Tap Accessibility, then tap Magnification.\n • Turn on Magnification shortcut.\n\n • Optional: To change your shortcut, tap Magnification shortcut, then choose one of these options:\n • Accessibility button: At the bottom of your screen, tap the accessibility button .\n • Hold volume keys: Press and hold both volume keys.\n • Triple-tap screen: Quickly tap screen 3 times. (This shortcut may slow down your device.)\n\n • Step 2: Use magnification\n\n • Zoom in and make everything bigger\n • Tap the accessibility button . (If you set up a different magnification shortcut, use that instead.)\n • Tap anywhere on the screen, except the keyboard or navigation bar.\n • Drag 2 fingers to move around the screen.\n • Pinch with 2 fingers to adjust zoom.\n • To stop magnification, use your magnification shortcut again.\n\n",
            R.drawable.ic_magnifier
        ),
        Tip(
            10,
            "Block bluetooth",
            "● On your Android device, open the Settings app.\n\n ● Locate Bluetooth and tap it.\n\n ● Turn on the Bluetooth if it is off.\n\n ● From the list of available devices, locate the one you are getting the pairing request from and tap the ℹor &gt; icon next to the device name. If not available, long tap the device name until the next window opens up.\n\n ● Finally, select the Forget device or Block option.\n\n",
            R.drawable.ic_block_bluethooth
        ),
        Tip(
            11,
            "Test your android",
            "● Download the TestMy phone app to check the status of your phone and health of your phone.\n\n ● https://play.google.com/store/apps/details?id=com.dart.testx\n\n",
            R.drawable.ic_test_your_android
        )

    )
}
