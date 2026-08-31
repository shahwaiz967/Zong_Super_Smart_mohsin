package com.appyeditors.smartbundle.ui.devicecodes.dataholder

import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ui.devicecodes.model.Tip

object TipData {
    val tips = listOf(
        Tip(
            1,
            "Enable Device Manager",
            "● Android Device Manager, which enables locating, tracking and securing an Android device." +
                    "\n\n ● With this service enabled, the user can locate a lost or stolen device, provided the location services are enabled. " +
                    "\n\n ● The new Android Device Manager service comes packaged with the new Google Play Store update. Once the Google Play Store is updated; it is simply a matter of enabling the Android Device Manager service.\n  Step 1 - Open the Settings App and go to the Security option.\n  Step 2 -Under Security menu, select the option Device Administrators.\n  Step 3 - Enable the Android Device Manager option." +
                    "\n\n ● Ensure that you have also enabled the GPS services from the Location menu option in the Settings app.",
            R.drawable.ic_device_manager
        ),
        Tip(
            2,
            "Setup Google Account",
            " ● Open your phone&apos;s Settings app." +
                    "\n\n ● Tap Accounts. If you don&apos;t see Accounts, tap Users and then accounts." +
                    "\n\n ● At the bottom, tap Add account." +
                    "\n\n ● Tap the type of account you want to add. " +
                    "\n\n ● To add your Google Account, tap Google. When you sign in with a Google Account, the email, contacts, calendar events, and other data associated with that account automatically sync with your phone." +
                    "\n\n ● To add a different personal account, tap Personal (IMAP) or Personal (POP3). " +
                    "\n\n ● Follow the on-screen instructions." +
                    "\n\n ● If you&apos;re adding accounts, you may need to enter your phone&apos;s pattern, PIN, or password for security.\n\n ",
            R.drawable.ic_setup_google_acoount
        ),
        Tip(
            3,
            "Enable USB Debugging",
            "● On the device, go to Settings &gt; About &gt;device&gt;" +
                    "\n\n ● Tap the Build number seven times to make Settings &gt; Developer options available." +
                    "\n\n ● Then enable the USB Debugging option." +
                    "\n\n ● Tip: You might also want to enable the Stay awake option, to prevent your Android device from sleeping while plugged into the USB port.\n\n",
            R.drawable.ic_usb_debugging
        ),
        Tip(
            4,
            "Owner Info on Lock Screen",
            "● Visit the Settings app." +
                    "\n\n ● Choose the Security or Lock Screen category." +
                    "\n\n ● On some Samsung phones, the Lock Screen category is found on the Device tab." +
                    "\n\n ● Choose Owner Info or Owner Information." +
                    "\n\n ● Ensure that there’s a check mark by the Show Owner Info on Lock Screen option." +
                    "\n\n ● Type text in the box." +
                    "\n\n ● You can type more than one line of text, though the information is displayed on the lock screen as a single line." +
                    "\n\n ● Click the OK button.\n\n",
            R.drawable.ic_owner_info
        ),
        Tip(
            5,
            "Internet Speed Indicator",
            " Speed indicators in the phone are use to display real time download and upload speed in your android device." +
                    "\n\n ● For that you have to download the internet speed meter app in your phone." +
                    "\n\n ● This app provides all the feature related to use of your internet." +
                    "\n\n  Like :-\n - Real time speed update in status bar and notification.." +
                    "\n - Daily traffic usage in notification.." +
                    "\n - Separate status for Mobile network and WiFi network.." +
                    "\n - Monitors your traffic data for the last 30 days.." +
                    "\n - Battery efficient.\n",
            R.drawable.ic_internet_speed_indicator
        ),
        Tip(
            6,
            "Gesture setting",
            "● First, open the Settings app in your phone.\n\n" +
                    " ● Then, scroll down through the menu options until you reach, and tap on, System.\n\n" +
                    " ● Then, tap on the Gestures selection in the menu.\n\n " +
                    "● Then go down and tap on the System Navigation option.\n\n " +
                    "● You should then see three options; the older 3-button navigation selection at the bottom, the more recent 2-button navigation in the middle and the new Gesture Navigation on top.\n\n " +
                    "● If you decide that gesture controls are not for you, you can repeat the same steps above and then tap on either the 3-button or 2-button navigation selections.\n\n",
            R.drawable.ic_device_manager
        ),
        Tip(
            7,
            "Memory Management",
            "● Keep your device software fresh by using the latest software version." +
                    "\n\n ● Restart your device daily." +
                    "\n\n ● Uninstall downloaded apps or close apps you&apos;re no longer using." +
                    "\n\n ● Delete unnecessary text messages (SMS), along with picture and video messages (MMS). You can even set the text message limit to delete messages automatically." +
                    "\n\n ● Change the setting for email synchronization to download only for the past three days." +
                    "\n ● Clear the browser cache, cookies, or history." +
                    "\n\n ● Transfer pictures/media to a computer, and remove them from the phone." +
                    "\n\n ● Delete call logs.\n\n",
            R.drawable.ic_memory_manage
        ),
        Tip(
            8,
            "Privacy and Security",
            "\n\n ●Follow these easy steps to protect the personal data on your Android devices, and don&apos;t forget that can include TVs and other dedicated devices as well as phones and tablets. Also note that the instructions below may differ slightly depending on your version of Android." +
                    "\n\n  1. Minimize Google’s data collection." +
                    "\n\n  2. Lock down your device." +
                    "\n • Use a PIN or ideally an alphanumeric password to lock your device." +
                    "\n • How: Settings &gt; Security &gt; Screen lock" +
                    "\n\n  3. Encrypt the device to protect the data stored on it." +
                    "\n • Note that a PIN or password needs to be set to do this, and the device needs to be plugged in." +
                    "\n • How: Settings &gt; Security &gt; Encrypt phone/tablet" +
                    "\n\n  4. Keep the device’s software up-to-date." +
                    "\n • Good advice for any device, not just Android." +
                    "\n • How: Settings &gt; About phone/tablet &gt; System Update" +
                    "\n\n  5. Be wary of third-party app stores." +
                    "\n • Also, don’t allow installation of apps from “unknown sources” unless you’re very confident in the source." +
                    "\n • How: Settings &gt; Security &gt; Unknown sources" +
                    "\n\n  6. When installing an app, check its permissions first." +
                    "\n • Think carefully about whether to continue installation if it’s requesting access to sensitive data. Seek out apps that require the minimum permissions necessary" +
                    "\n\n  7. Review permissions for installed apps." +
                    "\n • You may have missed changes during updates or perhaps changed your opinion of what’s acceptable.\n • Remove apps you no longer use, and consider replacing some with ones that request the minimum permissions necessary to do their jobs" +
                    "\n • How: Settings &gt; Apps &gt; [app name]" +
                    "\n\n  8. Consider which apps you want syncing with the cloud." +
                    "\n • Not syncing apps will limit the data they send to the cloud." +
                    "\n • How: Settings &gt; Accounts section &gt; [app name]" +
                    "\n\n  9. Hide private notifications." +
                    "\n • Stop apps from showing notification content in the lock screen (newer versions of Android only)." +
                    "\n • How: Settings &gt; Sound and notifications" +
                    "\n\n  10. Review default apps." +
                    "\n • Assess your default applications, making sure you trust critical communication apps like email, SMS, and browser (newer versions of Android only)." +
                    "\n • How: Settings &gt; Apps &gt; ⚙ icon &gt; Default" +
                    "\n\n  11. Don’t share your location with apps." +
                    "\n • Stop individual apps accessing your location (newer versions of Android only)." +
                    "\n • How: Settings &gt; Apps &gt; ⚙ icon &gt; App permissions &gt; Location\n\n",
            R.drawable.ic_privacy
        ),
        Tip(
            9,
            "Longer battery on smart phone",
            "● You can take several actions to extend your device’s battery life and make a charge last longer." +
                    "\n\n ● Choose settings that use less battery" +
                    "\n\n ● Depending on your device, you can use following steps to use your battery maximum:" +
                    "\n • Let your screen turn off sooner." +
                    "\n • Reduce screen brightness." +
                    "\n • Set the brightness to change automatically." +
                    "\n • Turn off keyboard sounds or vibrations." +
                    "\n • Restrict apps with high battery use." +
                    "\n • Turn on adaptive battery or battery optimization." +
                    "\n • Delete unused accounts.\n • Take care of your battery." +
                    "\n • Use the power adapter that came with your phone." +
                    "\n • Keep it cool." +
                    "\n • Charge as much or as little as needed." +
                    "\n • Stretch a low battery." +
                    "\n • Turn on battery saver or low power mode." +
                    "\n • Avoid actions that keep the screen on." +
                    "\n • Avoid constant internet connection." +
                    "\n • Avoid actions that process too much information." +
                    "\n • Limit connectivity and location." +
                    "\n • Fix battery problems that won’t go away." +
                    "\n • Restart your phone (reboot)." +
                    "\n • Check for Android updates." +
                    "\n • Check for app updates." +
                    "\n • Reset to factory settings.\n",
            R.drawable.ic_longerr_battery
        ),
        Tip(
            10,
            "General and useful Tips",
            "● Uninstall Apps You Don’t Need." +
                    "\n\n ● Use Digital Wellbeing Features." +
                    "\n\n ● Disable/Uninstall Bloatware." +
                    "\n\n ● Find Your Phone." +
                    "\n\n ● Choose Do Not Disturb Settings." +
                    "\n\n ● Digital Well being." +
                    "\n\n ● Make Sure Your Photos Back Up Automatically." +
                    "\n\n ● Google Assistant." +
                    "\n\n ● Manage Apps on the Web Play Store." +
                    "\n\n ● Notification History." +
                    "\n\n ● Use Power-Saving Modes." +
                    "\n\n ● System Dark Theme." +
                    "\n\n ● Manage Default Apps." +
                    "\n\n ● Turn on Developer Options." +
                    "\n\n ● Screen casting." +
                    "\n\n ● Notification Channels." +
                    "\n\n ● Customize Quick Settings." +
                    "\n\n ● Use (and Remove) Factory Reset Protection." +
                    "\n\n ● Save Offline Maps.\n\n",
            R.drawable.ic_general_tips
        ),
        Tip(
            11,
            "Search with your voice",
            "● Turn on voice search." +
                    "\n\n ● On your Android phone or tablet, open the Google app ." +
                    "\n\n ● At the top right, tap your Profile picture or initial Settings Voice." +
                    "\n\n ● Under Hey Google, tap Voice Match." +
                    "\n\n ● Turn on Hey Google." +
                    "\n\n ● Start a voice search." +
                    "\n\n ● On your Android phone or tablet, open the Google app ." +
                    "\n\n ● Say Hey Google or tap the Microphone .\n\n",
            R.drawable.ic_search_with_voice
        ),
        Tip(
            12,
            "Add your second language",
            "● Open the Settings app on your Android device." +
                    "\n\n ● Tap System.\n\n ● Tap Languages and input." +
                    "\n\n ● Tap Languages.\n\n ● Tap Add a Language." +
                    "\n\n ● Select your preferred language from the list by tapping on it.\n\n ",
            R.drawable.ic_add_second_language
        ),
        Tip(
            13,
            "Adjust phone screen size",
            "● You can customize how text and content displays on your device, and make your screen easier to view." +
                    "\n\n ● Change font size." +
                    "\n\n ● To make your font size smaller or larger:" +
                    "\n • Open your device&apos;s Settings app." +
                    "\n • Tap Accessibility Text and display." +
                    "\n • Tap Font size." +
                    "\n\n • Use the slider to choose your font size." +
                    "\n • Change display size" +
                    "\n\n ● To make items on your screen smaller or larger:" +
                    "\n • Open your device&apos;s Settings app." +
                    "\n • Tap Accessibility Display size." +
                    "\n • Use the slider to choose your display size.\n\n",
            R.drawable.ic_adjust_phone_screen_size
        ),
        Tip(
            14,
            "Automatic free up space",
            "● Android has a built-in tool to help you increase the amount of useable storage on your phone. It’s easy to find:" +
                    "\n\n • Go to your phone’s settings, and select “Storage.” You’ll see information on how much space is in use and a list of file categories." +
                    "\n • Tap on the “Free up space” button.\n • You’ll be moved to Google’s Files app — specifically, to its “Clean” feature, which offers suggestions on how to free up space by getting rid of junk files, deleted screenshots, large photos, backed-up media, and unused apps; there may be other suggestions as well.\n\n",
            R.drawable.ic_automatic_free_up_space
        ),
        Tip(
            15,
            "Data saver",
            "● To help use less mobile data on a limited data plan, you can turn on Data Saver." +
                    "\n\n ● This mode lets most apps and services get background data only via Wi-Fi. Currently active apps and services can use mobile data." +
                    "\n\n ● How to:-Open your phone&apos;s Settings app." +
                    "\n • Tap Network and internet Data Saver." +
                    "\n • Turn Data Saver on or off." +
                    "\n • In your status bar, when Data Saver is on, you’ll see the Data Saver icon." +
                    "\n • You’ll also see a notification at the top of your phone&apos;s Settings app." +
                    "\n",
            R.drawable.ic_data_saver
        ),
        Tip(
            16,
            "Picture in picture mode",
            "● Picture-in-picture shrinks the video into a small player that you can move around your home screen and position over other apps." +
                    "\n\n ● You can continue watching YouTube videos while using other apps on your mobile device with this feature turned on." +
                    "\n\n ● Picture-in-picture is turned on by default for all devices running Android 8.0 (Oreo) and above. " +
                    "\n• Go to your Android settings Apps and notifications Advanced Special app access Picture-in-picture. " +
                    "\n• Tap YouTube. • To turn on, tap Allow picture-in-picture. " +
                    "\n\n● To turn off picture-in-picture: " +
                    "\n• Go to your Android settings Apps and notifications Advanced Special app access Picture-in-picture. " +
                    "\n• Tap YouTube. • To turn off, tap Allow picture-in-picture.\n\n",
            R.drawable.ic_picture_in_pic_mode
        ),


    )
}
