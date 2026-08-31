package com.appyeditors.smartbundle.ads.config

import android.util.Log
import com.appyeditors.smartbundle.BuildConfig
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException
import com.google.firebase.remoteconfig.remoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings

/**
 * Fetches all Remote Config values from Firebase and writes them into [GlobalVariables].
 * Falls back silently to default values if Firebase is unreachable.
 */
class RemoteConfigs {

    private val fbRemoteConfig: FirebaseRemoteConfig = Firebase.remoteConfig
    private val TAG = "SmartBundleRemoteConfig"

    init {
        val configSettings = remoteConfigSettings {
            minimumFetchIntervalInSeconds = 1   // Set to 3600 in production
        }
        fbRemoteConfig.setConfigSettingsAsync(configSettings)
    }

    fun fetchAll(
        onSuccess: (() -> Unit)? = null,
        onFailure: ((String) -> Unit)? = null
    ) {
        fbRemoteConfig.fetchAndActivate().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Log.d(TAG, "Remote Config fetched successfully")
                try {
                    applyAdIds()
                    applyInterstitialFlags()
                    applyBannerNativeFlags()
                    applyExtras()
                    Log.d(TAG, "All Remote Config values applied")
                    onSuccess?.invoke()
                } catch (e: Exception) {
                    val msg = "Error applying remote configs: ${e.message}"
                    Log.e(TAG, msg, e)
                    onFailure?.invoke(msg)
                }
            } else {
                val exception = task.exception
                val msg = when (exception) {
                    is FirebaseRemoteConfigFetchThrottledException -> "Fetch throttled — using cached values"
                    is FirebaseRemoteConfigClientException         -> "Client error: ${exception.message}"
                    is FirebaseRemoteConfigServerException         -> "Server error: ${exception.message}"
                    else -> "Fetch failed: ${exception?.message ?: "Unknown error"}"
                }
                Log.e(TAG, msg, exception)
                onFailure?.invoke(msg)
            }
        }
    }

    // ── Ad Unit IDs ──────────────────────────────────────────────────────────
    private fun applyAdIds() {
        if(!BuildConfig.DEBUG){
            GlobalVariables.bannerId             = str("bannerId",            GlobalVariables.bannerId)
            GlobalVariables.collapsibleBannerId  = str("collapsibleBannerId", GlobalVariables.collapsibleBannerId)
            GlobalVariables.interstitialId       = str("interstitialId",      GlobalVariables.interstitialId)
            GlobalVariables.interstitialSplashId = str("interstitialSplashId",GlobalVariables.interstitialSplashId)
            GlobalVariables.nativeId             = str("nativeId",            GlobalVariables.nativeId)
            GlobalVariables.appOpenId            = str("appOpenId",           GlobalVariables.appOpenId)
            GlobalVariables.rewardedId           = str("rewardedId",          GlobalVariables.rewardedId)
        }
    }

    // ── Interstitial feature flags ────────────────────────────────────────────
    private fun applyInterstitialFlags() {
        GlobalVariables.splashAdType             = int("splashAdType",             GlobalVariables.splashAdType)
        GlobalVariables.interstitialOnTabSwitch  = int("interstitialOnTabSwitch",  GlobalVariables.interstitialOnTabSwitch)
        GlobalVariables.interstitialOnDialButton = int("interstitialOnDialButton", GlobalVariables.interstitialOnDialButton)
        GlobalVariables.interstitialOnboarding   = int("interstitialOnboarding",   GlobalVariables.interstitialOnboarding)
        GlobalVariables.rewardedIn4G             = int("rewardedIn4G",             GlobalVariables.rewardedIn4G)
        GlobalVariables.rewardedInSecretCodes    = int("rewardedInSecretCodes",    GlobalVariables.rewardedInSecretCodes)
    }

    // ── Banner / Native flags ─────────────────────────────────────────────────
    private fun applyBannerNativeFlags() {
        GlobalVariables.bannerAdType = int("appBannerAdType", GlobalVariables.bannerAdType)
        GlobalVariables.nativeInPackageLists = int("nativeInPackageLists", GlobalVariables.nativeInPackageLists)
        GlobalVariables.nativeInBalanceCheck = int("nativeInBalanceCheck", GlobalVariables.nativeInBalanceCheck)
        GlobalVariables.nativeInCityList     = int("nativeInCityList",     GlobalVariables.nativeInCityList)

        GlobalVariables.homeBannerType          = int("homeBannerType",          GlobalVariables.homeBannerType)
        GlobalVariables.smsBannerType           = int("smsBannerType",           GlobalVariables.smsBannerType)
        GlobalVariables.internetBannerType      = int("internetBannerType",       GlobalVariables.internetBannerType)
        GlobalVariables.balanceBannerType       = int("balanceBannerType",        GlobalVariables.balanceBannerType)
        GlobalVariables.cityBannerType          = int("cityBannerType",           GlobalVariables.cityBannerType)
        GlobalVariables.fourGBannerType         = int("fourGBannerType",          GlobalVariables.fourGBannerType)
        GlobalVariables.secretCodesBannerType   = int("secretCodesBannerType",    GlobalVariables.secretCodesBannerType)
        GlobalVariables.onboardingBannerType    = int("onboardingBannerType",     GlobalVariables.onboardingBannerType)
    }

    // ── Extra flags ───────────────────────────────────────────────────────────
    private fun applyExtras() {
        GlobalVariables.showAds                = fbRemoteConfig.getBoolean("showAds").let {
            // Only overwrite if key exists in firebase; getBoolean returns false for missing key
            // but we default showAds=true, so only disable if explicitly set to false
            val raw = fbRemoteConfig.getString("showAds")
            if (raw.isEmpty()) GlobalVariables.showAds else it
        }
        GlobalVariables.enableCooldown         = fbRemoteConfig.getBoolean("enableCooldown")
        GlobalVariables.forceUpdateVersionCode = int("forceUpdateVersionCode", GlobalVariables.forceUpdateVersionCode)
        GlobalVariables.privacyPolicyLink      = str("privacyPolicyLink",      GlobalVariables.privacyPolicyLink)

        val splashTimer = fbRemoteConfig.getLong("splashLoadingTimerMs")
        if (splashTimer > 0L) GlobalVariables.splashLoadingTimerMs = splashTimer

        val cooldown = fbRemoteConfig.getLong("interstitialCooldownMs")
        if (cooldown > 0L) GlobalVariables.interstitialCooldownMs = cooldown

        val dialogTimer = fbRemoteConfig.getLong("interDialogueTimerMs")
        if (dialogTimer > 0L) GlobalVariables.interDialogueTimerMs = dialogTimer
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private fun str(key: String, default: String): String =
        fbRemoteConfig.getString(key).ifEmpty { default }

    private fun int(key: String, default: Int): Int =
        fbRemoteConfig.getLong(key).toInt().let { if (it == 0 && default != 0) default else it }
}
