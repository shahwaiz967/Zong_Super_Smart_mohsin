package com.appyeditors.smartbundle.ads

import android.app.Activity
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd
import com.google.android.gms.ads.appopen.AppOpenAd.AppOpenAdLoadCallback
import com.appyeditors.smartbundle.MyApplication
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.utils.UtilSharedPrefereces
import java.util.Date

class AppOpenManager {

    private var loadCallback: AppOpenAdLoadCallback? = null
    private var loadTime: Long = 0


    /**
     * Request an ad
     */
    fun fetchAd(activity: Activity) {
        val appOpenConfig = GlobalVariables.adsConfig.appOpen
        if (!GlobalVariables.extraConfig.showAds || !appOpenConfig.isAdEnable || isAdAvailable) {
            return
        }

        val request = adRequest
        AppOpenAd.load(
            activity,
            appOpenConfig.adId,
            request,
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdLoaded(ad: AppOpenAd) {
                    appOpenAd = ad

                    loadTime = Date().time

                    Log.d("LOAD_CALLED","will load adddd")

                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    //Timber.tag(LOG_TAG).d("onAdFailedToLoad: %s", loadAdError.message)
                }
            }
        )
    }

    private fun wasLoadTimeLessThanNHoursAgo(numHours: Long): Boolean {
        val dateDifference = (Date()).time - this.loadTime
        val numMilliSecondsPerHour: Long = 3600000
        return (dateDifference < (numMilliSecondsPerHour * numHours))
    }

    private val adRequest: AdRequest
        /**
         * Creates and returns ad request.
         */
        get() = AdRequest.Builder().build()

    val isAdAvailable: Boolean
        /**
         * Utility method that checks if ad exists and can be shown.
         */
        get() = appOpenAd != null && wasLoadTimeLessThanNHoursAgo(4)

    fun showAdIfAvailable(currentActivity: Activity) {
        Log.d(LOG_TAG, "Will show ad.")
        // Only show ad if there is not already an app open ad currently showing
        // and an ad is available.
        if (!isShowingAd && isAdAvailable && !MyApplication.isInterstitialAdShowing) {


            val fullScreenContentCallback: FullScreenContentCallback =
                object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        // Set the reference to null so isAdAvailable() returns false.
                        appOpenAd = null
                        isShowingAd = false
                        if (UtilSharedPrefereces(currentActivity).isAppOpenActive) {
                            fetchAd(currentActivity)
                        }
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        //Do Something
                    }

                    override fun onAdShowedFullScreenContent() {
                        isShowingAd = true
                    }
                }

            appOpenAd!!.fullScreenContentCallback = fullScreenContentCallback
            appOpenAd!!.show(currentActivity)
        } else {
            Log.d(LOG_TAG, "Can not show ad.")
            if (UtilSharedPrefereces(currentActivity).isAppOpenActive) {
                fetchAd(currentActivity)
            }
        }
    }

    companion object {
        private const val LOG_TAG = "AppOpenManager"
        private var isShowingAd = false
        private var appOpenAd: AppOpenAd? = null

    }
}
