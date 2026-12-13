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
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * Size / layout constants matching [com.appyeditors.smartbundle.ads.AdManager.displayBannerAd].
 */
object RemoteAdSize {
    const val NONE = 0
    const val BANNER = 1
    const val COLLAPSIBLE_TOP = 2
    const val COLLAPSIBLE_BOTTOM = 3
    const val NATIVE_SMALL = 4
    const val NATIVE_MEDIUM = 5
}

object AdFormat {
    const val APP_OPEN = "app_open"
    const val INTERSTITIAL = "interstitial"
    const val REWARDED = "rewarded"
    const val BANNER = "banner"
    const val COLLAPSIBLE_BANNER = "collapsible_banner"
    const val NATIVE = "native"
}

@Serializable
data class AdItem(
    @SerialName("id")
    val adId: String = "",
    @SerialName("isEnable")
    val isAdEnable: Boolean = false,
    @SerialName("adFormat")
    val adFormat: String = "",
    @SerialName("adSize")
    val adSize: Int = RemoteAdSize.NONE
)

@Serializable
data class RemoteAdsConfig(
    // ── App Open & Splash ─────────────────────────────────────────────────────
    @SerialName("appOpen")
    val appOpen: AdItem = AdItem(
        adId = GlobalVariables.appOpenId,
        adFormat = AdFormat.APP_OPEN
    ),
    @SerialName("splash_appOpen")
    val splashAppOpen: AdItem = AdItem(
        adId = GlobalVariables.appOpenId,
        adFormat = AdFormat.APP_OPEN
    ),
    @SerialName("splash_inter")
    val splashInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialSplashId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("splash_native")
    val splashNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),

    // ── Intro & Onboarding ────────────────────────────────────────────────────
    @SerialName("introOne_banner")
    val introOneBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("introTwo_banner")
    val introTwoBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("getStarted_banner")
    val getStartedBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("deviceCodesOnboarding_banner")
    val deviceCodesOnboardingBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("fourGBoarding_native")
    val fourGBoardingAd: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),

    // ── Home & Exit Dialog ────────────────────────────────────────────────────
    @SerialName("home_banner")
    val homeBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("home_native")
    val homeNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),
    @SerialName("home_inter")
    val homeInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("exitDialog_native")
    val exitDialogNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),

    // ── Packages (All-In-One, Internet, SMS, City, International, Device) ────
    @SerialName("allInOne_banner")
    val allInOneBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("allInOneTab_inter")
    val allInOneTabInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("internet_banner")
    val internetBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("internetTab_inter")
    val internetTabInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("sms_banner")
    val smsBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("smsTab_inter")
    val smsTabInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("city_banner")
    val cityBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("international_banner")
    val internationalBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("deviceOffers_banner")
    val deviceOffersBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("deviceOffersDial_inter")
    val deviceOffersDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("importantSimCodes_banner")
    val importantSimCodesBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("importantSimCodesDial_inter")
    val importantSimCodesDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("packageList_native")
    val packageListNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),
    @SerialName("otherList_native")
    val otherListNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),

    // ── Other Utility / Balance / Emergency Screens ──────────────────────────
    @SerialName("advanceBalance_native")
    val advanceBalanceNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),
    @SerialName("advanceBalanceDial_inter")
    val advanceBalanceDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("balanceCheck_native")
    val balanceCheckNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),
    @SerialName("balanceCheckDial_inter")
    val balanceCheckDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("checkMb_native")
    val checkMbNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),
    @SerialName("checkMbDial_inter")
    val checkMbDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("emergencyNumbers_native")
    val emergencyNumbersNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),
    @SerialName("emergencyNumbersDial_inter")
    val emergencyNumbersDialInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),

    // ── Device Codes / Secret Codes ──────────────────────────────────────────
    @SerialName("deviceCodes_native")
    val deviceCodesNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_SMALL
    ),
    @SerialName("deviceCodes_rewarded")
    val deviceCodesRewarded: AdItem = AdItem(
        adId = GlobalVariables.rewardedId,
        adFormat = AdFormat.REWARDED
    ),
    @SerialName("deviceCodes_inter")
    val deviceCodesInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),

    // ── 4G Tools ─────────────────────────────────────────────────────────────
    @SerialName("fourG_banner")
    val fourGBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("fourG_rewarded")
    val fourGRewarded: AdItem = AdItem(
        adId = GlobalVariables.rewardedId,
        adFormat = AdFormat.REWARDED
    ),
    @SerialName("fourGBack_inter")
    val fourGBackInter: AdItem = AdItem(
        adId = GlobalVariables.interstitialId,
        adFormat = AdFormat.INTERSTITIAL
    ),
    @SerialName("dataUsage_banner")
    val dataUsageBanner: AdItem = AdItem(
        adId = GlobalVariables.bannerId,
        adFormat = AdFormat.BANNER,
        adSize = RemoteAdSize.BANNER
    ),
    @SerialName("lteMode_native")
    val lteModeNative: AdItem = AdItem(
        adId = GlobalVariables.nativeId,
        adFormat = AdFormat.NATIVE,
        adSize = RemoteAdSize.NATIVE_MEDIUM
    ),
    @SerialName("netSpeed_banner")
    val netSpeedBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_BOTTOM
    ),
    @SerialName("netSpeed_rewarded")
    val netSpeedRewarded: AdItem = AdItem(
        adId = GlobalVariables.rewardedId,
        adFormat = AdFormat.REWARDED
    ),
    @SerialName("signalStrength_banner")
    val signalStrengthBanner: AdItem = AdItem(
        adId = GlobalVariables.bannerId,
        adFormat = AdFormat.BANNER,
        adSize = RemoteAdSize.BANNER
    ),
    @SerialName("simInfo_banner")
    val simInfoBanner: AdItem = AdItem(
        adId = GlobalVariables.bannerId,
        adFormat = AdFormat.BANNER,
        adSize = RemoteAdSize.BANNER
    ),
    @SerialName("speedTest_banner")
    val speedTestBanner: AdItem = AdItem(
        adId = GlobalVariables.collapsibleBannerId,
        adFormat = AdFormat.COLLAPSIBLE_BANNER,
        adSize = RemoteAdSize.COLLAPSIBLE_TOP
    ),
    @SerialName("speedTest_rewarded")
    val speedTestRewarded: AdItem = AdItem(
        adId = GlobalVariables.rewardedId,
        adFormat = AdFormat.REWARDED
    )
)

@Serializable
data class RemoteExtraConfig(
    /** When false, NO ads are shown anywhere in the app. */
    @SerialName("showAds")
    val showAds: Boolean = false,
    /** 1 = App Open, 2 = Interstitial, 0 = No ad */
    @SerialName("splashAdType")
    val splashAdType: Int = 1,
    @SerialName("splashLoadingTimerMs")
    val splashLoadingTimerMs: Long = 16_000L,
    @SerialName("enableCooldown")
    val enableCooldown: Boolean = true,
    @SerialName("interstitialCooldownMs")
    val interstitialCooldownMs: Long = 30_000L,
    @SerialName("interDialogueTimerMs")
    val interDialogueTimerMs: Long = 5_000L,
    @SerialName("forceUpdateVersionCode")
    val forceUpdateVersionCode: Int = 5,
    @SerialName("privacyPolicyLink")
    val privacyPolicyLink: String = "https://appyeditors.blogspot.com/p/privacy-policy.html"
)

/**
 * Fetches all Remote Config values from Firebase and writes them into [GlobalVariables].
 * Falls back silently to default values if Firebase is unreachable.
 */
class RemoteConfigs {

    private val fbRemoteConfig: FirebaseRemoteConfig = Firebase.remoteConfig
    private val TAG = "SmartBundleRemoteConfig"

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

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
                    applyAdsConfig()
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

    // ── Per-screen Ads Config (JSON) ─────────────────────────────────────────
    private fun applyAdsConfig() {
        val defaults = RemoteAdsConfig()
        val rawJson = fbRemoteConfig.getString(REMOTE_ADS_CONFIG_KEY)
        if (rawJson.isBlank()) {
            GlobalVariables.adsConfig = defaults
            Log.d(TAG, "$REMOTE_ADS_CONFIG_KEY empty — using default RemoteAdsConfig")
            return
        }

        val parsed = json.decodeFromString<RemoteAdsConfig>(rawJson)
        GlobalVariables.adsConfig = if (BuildConfig.DEBUG) {
            keepDebugIds(parsed, defaults)
        } else {
            keepDefaultIdsIfBlank(parsed, defaults)
        }
    }

    private fun keepDebugIds(parsed: RemoteAdsConfig, d: RemoteAdsConfig): RemoteAdsConfig =
        parsed.copy(
            appOpen = parsed.appOpen.copy(adId = d.appOpen.adId),
            splashAppOpen = parsed.splashAppOpen.copy(adId = d.splashAppOpen.adId),
            splashInter = parsed.splashInter.copy(adId = d.splashInter.adId),
            splashNative = parsed.splashNative.copy(adId = d.splashNative.adId),
            introOneBanner = parsed.introOneBanner.copy(adId = d.introOneBanner.adId),
            introTwoBanner = parsed.introTwoBanner.copy(adId = d.introTwoBanner.adId),
            getStartedBanner = parsed.getStartedBanner.copy(adId = d.getStartedBanner.adId),
            deviceCodesOnboardingBanner = parsed.deviceCodesOnboardingBanner.copy(adId = d.deviceCodesOnboardingBanner.adId),
            fourGBoardingAd = parsed.fourGBoardingAd.copy(adId = d.fourGBoardingAd.adId),
            homeBanner = parsed.homeBanner.copy(adId = d.homeBanner.adId),
            homeNative = parsed.homeNative.copy(adId = d.homeNative.adId),
            homeInter = parsed.homeInter.copy(adId = d.homeInter.adId),
            exitDialogNative = parsed.exitDialogNative.copy(adId = d.exitDialogNative.adId),
            allInOneBanner = parsed.allInOneBanner.copy(adId = d.allInOneBanner.adId),
            allInOneTabInter = parsed.allInOneTabInter.copy(adId = d.allInOneTabInter.adId),
            internetBanner = parsed.internetBanner.copy(adId = d.internetBanner.adId),
            internetTabInter = parsed.internetTabInter.copy(adId = d.internetTabInter.adId),
            smsBanner = parsed.smsBanner.copy(adId = d.smsBanner.adId),
            smsTabInter = parsed.smsTabInter.copy(adId = d.smsTabInter.adId),
            cityBanner = parsed.cityBanner.copy(adId = d.cityBanner.adId),
            internationalBanner = parsed.internationalBanner.copy(adId = d.internationalBanner.adId),
            deviceOffersBanner = parsed.deviceOffersBanner.copy(adId = d.deviceOffersBanner.adId),
            deviceOffersDialInter = parsed.deviceOffersDialInter.copy(adId = d.deviceOffersDialInter.adId),
            importantSimCodesBanner = parsed.importantSimCodesBanner.copy(adId = d.importantSimCodesBanner.adId),
            importantSimCodesDialInter = parsed.importantSimCodesDialInter.copy(adId = d.importantSimCodesDialInter.adId),
            packageListNative = parsed.packageListNative.copy(adId = d.packageListNative.adId),
            otherListNative = parsed.otherListNative.copy(adId = d.otherListNative.adId),
            advanceBalanceNative = parsed.advanceBalanceNative.copy(adId = d.advanceBalanceNative.adId),
            advanceBalanceDialInter = parsed.advanceBalanceDialInter.copy(adId = d.advanceBalanceDialInter.adId),
            balanceCheckNative = parsed.balanceCheckNative.copy(adId = d.balanceCheckNative.adId),
            balanceCheckDialInter = parsed.balanceCheckDialInter.copy(adId = d.balanceCheckDialInter.adId),
            checkMbNative = parsed.checkMbNative.copy(adId = d.checkMbNative.adId),
            checkMbDialInter = parsed.checkMbDialInter.copy(adId = d.checkMbDialInter.adId),
            emergencyNumbersNative = parsed.emergencyNumbersNative.copy(adId = d.emergencyNumbersNative.adId),
            emergencyNumbersDialInter = parsed.emergencyNumbersDialInter.copy(adId = d.emergencyNumbersDialInter.adId),
            deviceCodesNative = parsed.deviceCodesNative.copy(adId = d.deviceCodesNative.adId),
            deviceCodesRewarded = parsed.deviceCodesRewarded.copy(adId = d.deviceCodesRewarded.adId),
            deviceCodesInter = parsed.deviceCodesInter.copy(adId = d.deviceCodesInter.adId),
            fourGBanner = parsed.fourGBanner.copy(adId = d.fourGBanner.adId),
            fourGRewarded = parsed.fourGRewarded.copy(adId = d.fourGRewarded.adId),
            fourGBackInter = parsed.fourGBackInter.copy(adId = d.fourGBackInter.adId),
            dataUsageBanner = parsed.dataUsageBanner.copy(adId = d.dataUsageBanner.adId),
            lteModeNative = parsed.lteModeNative.copy(adId = d.lteModeNative.adId),
            netSpeedBanner = parsed.netSpeedBanner.copy(adId = d.netSpeedBanner.adId),
            netSpeedRewarded = parsed.netSpeedRewarded.copy(adId = d.netSpeedRewarded.adId),
            signalStrengthBanner = parsed.signalStrengthBanner.copy(adId = d.signalStrengthBanner.adId),
            simInfoBanner = parsed.simInfoBanner.copy(adId = d.simInfoBanner.adId),
            speedTestBanner = parsed.speedTestBanner.copy(adId = d.speedTestBanner.adId),
            speedTestRewarded = parsed.speedTestRewarded.copy(adId = d.speedTestRewarded.adId)
        )

    private fun keepDefaultIdsIfBlank(parsed: RemoteAdsConfig, d: RemoteAdsConfig): RemoteAdsConfig =
        parsed.copy(
            appOpen = parsed.appOpen.withFallbackId(d.appOpen.adId),
            splashAppOpen = parsed.splashAppOpen.withFallbackId(d.splashAppOpen.adId),
            splashInter = parsed.splashInter.withFallbackId(d.splashInter.adId),
            splashNative = parsed.splashNative.withFallbackId(d.splashNative.adId),
            introOneBanner = parsed.introOneBanner.withFallbackId(d.introOneBanner.adId),
            introTwoBanner = parsed.introTwoBanner.withFallbackId(d.introTwoBanner.adId),
            getStartedBanner = parsed.getStartedBanner.withFallbackId(d.getStartedBanner.adId),
            deviceCodesOnboardingBanner = parsed.deviceCodesOnboardingBanner.withFallbackId(d.deviceCodesOnboardingBanner.adId),
            fourGBoardingAd = parsed.fourGBoardingAd.withFallbackId(d.fourGBoardingAd.adId),
            homeBanner = parsed.homeBanner.withFallbackId(d.homeBanner.adId),
            homeNative = parsed.homeNative.withFallbackId(d.homeNative.adId),
            homeInter = parsed.homeInter.withFallbackId(d.homeInter.adId),
            exitDialogNative = parsed.exitDialogNative.withFallbackId(d.exitDialogNative.adId),
            allInOneBanner = parsed.allInOneBanner.withFallbackId(d.allInOneBanner.adId),
            allInOneTabInter = parsed.allInOneTabInter.withFallbackId(d.allInOneTabInter.adId),
            internetBanner = parsed.internetBanner.withFallbackId(d.internetBanner.adId),
            internetTabInter = parsed.internetTabInter.withFallbackId(d.internetTabInter.adId),
            smsBanner = parsed.smsBanner.withFallbackId(d.smsBanner.adId),
            smsTabInter = parsed.smsTabInter.withFallbackId(d.smsTabInter.adId),
            cityBanner = parsed.cityBanner.withFallbackId(d.cityBanner.adId),
            internationalBanner = parsed.internationalBanner.withFallbackId(d.internationalBanner.adId),
            deviceOffersBanner = parsed.deviceOffersBanner.withFallbackId(d.deviceOffersBanner.adId),
            deviceOffersDialInter = parsed.deviceOffersDialInter.withFallbackId(d.deviceOffersDialInter.adId),
            importantSimCodesBanner = parsed.importantSimCodesBanner.withFallbackId(d.importantSimCodesBanner.adId),
            importantSimCodesDialInter = parsed.importantSimCodesDialInter.withFallbackId(d.importantSimCodesDialInter.adId),
            packageListNative = parsed.packageListNative.withFallbackId(d.packageListNative.adId),
            otherListNative = parsed.otherListNative.withFallbackId(d.otherListNative.adId),
            advanceBalanceNative = parsed.advanceBalanceNative.withFallbackId(d.advanceBalanceNative.adId),
            advanceBalanceDialInter = parsed.advanceBalanceDialInter.withFallbackId(d.advanceBalanceDialInter.adId),
            balanceCheckNative = parsed.balanceCheckNative.withFallbackId(d.balanceCheckNative.adId),
            balanceCheckDialInter = parsed.balanceCheckDialInter.withFallbackId(d.balanceCheckDialInter.adId),
            checkMbNative = parsed.checkMbNative.withFallbackId(d.checkMbNative.adId),
            checkMbDialInter = parsed.checkMbDialInter.withFallbackId(d.checkMbDialInter.adId),
            emergencyNumbersNative = parsed.emergencyNumbersNative.withFallbackId(d.emergencyNumbersNative.adId),
            emergencyNumbersDialInter = parsed.emergencyNumbersDialInter.withFallbackId(d.emergencyNumbersDialInter.adId),
            deviceCodesNative = parsed.deviceCodesNative.withFallbackId(d.deviceCodesNative.adId),
            deviceCodesRewarded = parsed.deviceCodesRewarded.withFallbackId(d.deviceCodesRewarded.adId),
            deviceCodesInter = parsed.deviceCodesInter.withFallbackId(d.deviceCodesInter.adId),
            fourGBanner = parsed.fourGBanner.withFallbackId(d.fourGBanner.adId),
            fourGRewarded = parsed.fourGRewarded.withFallbackId(d.fourGRewarded.adId),
            fourGBackInter = parsed.fourGBackInter.withFallbackId(d.fourGBackInter.adId),
            dataUsageBanner = parsed.dataUsageBanner.withFallbackId(d.dataUsageBanner.adId),
            lteModeNative = parsed.lteModeNative.withFallbackId(d.lteModeNative.adId),
            netSpeedBanner = parsed.netSpeedBanner.withFallbackId(d.netSpeedBanner.adId),
            netSpeedRewarded = parsed.netSpeedRewarded.withFallbackId(d.netSpeedRewarded.adId),
            signalStrengthBanner = parsed.signalStrengthBanner.withFallbackId(d.signalStrengthBanner.adId),
            simInfoBanner = parsed.simInfoBanner.withFallbackId(d.simInfoBanner.adId),
            speedTestBanner = parsed.speedTestBanner.withFallbackId(d.speedTestBanner.adId),
            speedTestRewarded = parsed.speedTestRewarded.withFallbackId(d.speedTestRewarded.adId)
        )

    private fun AdItem.withFallbackId(defaultId: String): AdItem =
        if (adId.isBlank()) copy(adId = defaultId) else this

    // ── Extra config (JSON) ──────────────────────────────────────────────────
    private fun applyExtras() {
        val defaults = RemoteExtraConfig()
        val rawJson = fbRemoteConfig.getString(REMOTE_EXTRA_CONFIG_KEY)
        if (rawJson.isBlank()) {
            GlobalVariables.extraConfig = defaults
            Log.d(TAG, "$REMOTE_EXTRA_CONFIG_KEY empty — using default RemoteExtraConfig")
            return
        }

        val parsed = json.decodeFromString<RemoteExtraConfig>(rawJson)
        GlobalVariables.extraConfig = parsed.copy(
            splashLoadingTimerMs = if (parsed.splashLoadingTimerMs > 0L) parsed.splashLoadingTimerMs else defaults.splashLoadingTimerMs,
            interstitialCooldownMs = if (parsed.interstitialCooldownMs > 0L) parsed.interstitialCooldownMs else defaults.interstitialCooldownMs,
            interDialogueTimerMs = if (parsed.interDialogueTimerMs > 0L) parsed.interDialogueTimerMs else defaults.interDialogueTimerMs,
            privacyPolicyLink = parsed.privacyPolicyLink.ifBlank { defaults.privacyPolicyLink }
        )
    }

    companion object {
        const val REMOTE_ADS_CONFIG_KEY = "remote_ads_config"
        const val REMOTE_EXTRA_CONFIG_KEY = "remote_extra_config"
    }
}
