package com.appyeditors.smartbundle.ads.managers

import android.app.Activity
import android.util.Log
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd

object AppOpenSplashManager {
    private var mSplashAd: AppOpenAd? = null
    private val TAG = "AppOpenSplashManager"

    fun isSplashAdReady(): Boolean = mSplashAd != null

    fun loadSplashAd(
        activity: Activity,
        adUnitId: String,
        onLoaded: () -> Unit,
        onFailed: () -> Unit
    ) {
        if (isSplashAdReady()) {
            onLoaded()
            return
        }

        val request = AdRequest.Builder().build()
        AppOpenAd.load(
            activity,
            adUnitId,
            request,
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdLoaded(ad: AppOpenAd) {
                    mSplashAd = ad
                    Log.d(TAG, "Splash App Open Ad Loaded")
                    onLoaded()
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    mSplashAd = null
                    Log.e(TAG, "Splash App Open Ad Failed to Load: ${loadAdError.message}")
                    onFailed()
                }
            }
        )
    }

    fun showLoadedSplashAd(activity: Activity, onDismissed: () -> Unit): Boolean {
        val ad = mSplashAd
        if (ad == null) {
            Log.d(TAG, "Splash App Open Ad not ready to show")
            return false
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                mSplashAd = null
                GlobalVariables.isAppOpenAdShowing = false
                onDismissed()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                mSplashAd = null
                GlobalVariables.isAppOpenAdShowing = false
                Log.e(TAG, "Splash App Open Ad failed to show: ${adError.message}")
                onDismissed()
            }

            override fun onAdShowedFullScreenContent() {
                GlobalVariables.isAppOpenAdShowing = true
                Log.d(TAG, "Splash App Open Ad showed")
            }
        }
        ad.show(activity)
        return true
    }
}
