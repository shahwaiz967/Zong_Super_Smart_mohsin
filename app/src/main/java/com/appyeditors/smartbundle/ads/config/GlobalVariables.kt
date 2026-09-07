package com.appyeditors.smartbundle.ads.config

import com.appyeditors.smartbundle.BuildConfig

/**
 * Central store for all Remote Config–driven flags and ad IDs.
 * Defaults are used when Firebase Remote Config is unavailable (no internet / first install).
 * All values are overwritten in RemoteConfigs.fetchAll().
 */
object GlobalVariables {

    // ─── App state flags ───────────────────────────────────────────────────────
    var isAppOpenAdShowing: Boolean = false
    var isInterstitialShowing: Boolean = false
    var isItANewUser: Boolean = true

    // ─── Master toggle ─────────────────────────────────────────────────────────
    /** When false, NO ads are shown anywhere in the app. */
    var showAds: Boolean = true

    // ─── Ad Unit IDs ───────────────────────────────────────────────────────────
    var bannerId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/6300978111" else "ca-app-pub-8108236472986627/8514469434"
    var collapsibleBannerId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/9214589741" else "ca-app-pub-8108236472986627/8514469434"
    var interstitialId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/1033173712" else "ca-app-pub-8108236472986627/9639848849"
    var interstitialSplashId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/1033173712" else "ca-app-pub-8108236472986627/9639848849"
    var nativeId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/2247696110" else "ca-app-pub-8108236472986627/3262142758"
    var appOpenId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/9257395921" else "ca-app-pub-8108236472986627/2795093100"
    var rewardedId = if (BuildConfig.DEBUG) "ca-app-pub-3940256099942544/5224354917" else "ca-app-pub-8108236472986627/5690690775"

    // ─── Splash config ─────────────────────────────────────────────────────────
    /** 1 = App Open, 2 = Interstitial, 0 = No ad */
    var splashAdType: Int = 1
    var splashLoadingTimerMs: Long = 16_000L

    // ─── Interstitial feature flags (1 = enabled, 0 = disabled) ────────────────
    var interstitialOnTabSwitch: Int = 1      // SmsActivity / InternetActivity tab changes
    var interstitialOnDialButton: Int = 1     // Balance / MB Check dial button
    var interstitialOnboarding: Int = 1       // IntroInfoOne/Two NEXT button

    // ─── Rewarded feature flags ────────────────────────────────────────────────
    var rewardedIn4G: Int = 1                 // 4G Internet screen
    var rewardedInSecretCodes: Int = 1        // Secret Codes / Device Codes screen

    // ─── Native ad feature flags ───────────────────────────────────────────────
    var nativeInPackageLists: Int = 1         // Every 3rd card in SMS/Internet/AllInOne lists
    var bannerAdType: Int = 1
    var nativeInBalanceCheck: Int = 1         // Large native in Balance/MB/Advance screens
    var nativeInCityList: Int = 1             // Between 1st and 2nd city item

    // ─── Banner flags per screen (0=none, 1=regular, 2=collapsible top, 3=collapsible bottom) ─
    var homeBannerType: Int = 3               // HomeActivity — collapsible bottom
    var smsBannerType: Int = 3
    var internetBannerType: Int = 3
    var balanceBannerType: Int = 3
    var cityBannerType: Int = 3
    var fourGBannerType: Int = 3
    var secretCodesBannerType: Int = 3
    var onboardingBannerType: Int = 3

    // ─── Cooldown ──────────────────────────────────────────────────────────────
    var enableCooldown: Boolean = true
    var interstitialCooldownMs: Long = 30_000L  // 30 seconds global cooldown

    // ─── Misc ─────────────────────────────────────────────────────────────────
    var forceUpdateVersionCode: Int = 5
    var interDialogueTimerMs: Long =
        5_000L     // Loading dialog duration before showing interstitial
    var privacyPolicyLink: String = "https://appyeditors.blogspot.com/p/privacy-policy.html"
}
