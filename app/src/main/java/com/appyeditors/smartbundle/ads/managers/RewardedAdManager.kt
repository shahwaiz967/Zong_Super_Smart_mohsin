package com.appyeditors.smartbundle.ads.managers

import android.app.Activity
import android.util.Log
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager.buildDialog
import com.appyeditors.smartbundle.ads.managers.InterstitialManager.dismissDialog
import com.appyeditors.smartbundle.ads.managers.InterstitialManager.showDialog
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

/**
 * Manages Rewarded Ads for high‑value screens (4G Internet, Secret Codes).
 *
 * Usage:
 *   RewardedAdManager.show(
 *       activity      = this,
 *       remoteFlag    = GlobalVariables.rewardedIn4G,
 *       onRewarded    = { /* user earned reward — unlock content */ },
 *       onSkipped     = { /* user skipped — show limited content or nothing */ }
 *   )
 */
object RewardedAdManager {

    private var mAd: RewardedAd? = null
    private val TAG = "RewardedAdManager"

    // ── Pre‑load ──────────────────────────────────────────────────────────────
    fun preload(context: android.content.Context, adUnitId: String = GlobalVariables.rewardedId) {
        if (!GlobalVariables.extraConfig.showAds || mAd != null) return

        Log.d(TAG, "preload: starting load for $adUnitId")
        RewardedAd.load(context, adUnitId, AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    Log.d(TAG, "preload: Rewarded ad loaded successfully")
                    mAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "preload: failed to load (code=${error.code}, message=${error.message})")
                    mAd = null
                }
            })
    }

    // ── Show ──────────────────────────────────────────────────────────────────
    /**
     * Shows a rewarded ad. Loads on demand if not pre‑loaded.
     *
     * @param remoteFlag   Remote Config flag (0 = disabled).
     * @param onRewarded   User watched full ad → unlock content.
     * @param onSkipped    User skipped / ad failed → handle gracefully.
     */
    fun show(
        activity: Activity,
        adUnitId: String = GlobalVariables.rewardedId,
        remoteFlag: Int = 1,
        onRewarded: () -> Unit,
        onSkipped: () -> Unit
    ) {
        Log.d(TAG, "show: requested. showAds=${GlobalVariables.extraConfig.showAds}, remoteFlag=$remoteFlag, adUnitId=$adUnitId")
        if (!GlobalVariables.extraConfig.showAds || remoteFlag == 0) {
            Log.d(TAG, "show: ads disabled or remoteFlag is 0. Skipping.")
            onRewarded()
            return
        }

        var userEarned = false

        fun displayAd(ad: RewardedAd) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdShowedFullScreenContent() {
                    Log.d(TAG, "onAdShowedFullScreenContent: Rewarded ad showing")
                }
                override fun onAdDismissedFullScreenContent() {
                    Log.d(TAG, "onAdDismissedFullScreenContent: Rewarded ad dismissed. userEarned=$userEarned")
                    mAd = null
                    preload(activity.applicationContext, adUnitId)
                    if (userEarned) onRewarded() else onSkipped()
                }
                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    Log.e(TAG, "onAdFailedToShowFullScreenContent: error code=${error.code}, message=${error.message}")
                    mAd = null
                    preload(activity.applicationContext, adUnitId)
                    onSkipped()
                }
            }
            ad.show(activity) { _ ->
                Log.d(TAG, "onUserEarnedReward: User earned reward!")
                userEarned = true
            }
        }

        if (mAd != null) {
            Log.d(TAG, "show: using pre-loaded ad")
            displayAd(mAd!!)
        } else {
            Log.d(TAG, "show: no pre-loaded ad, loading on demand...")
            val dialog = buildDialog(activity)
            showDialog(activity, dialog)
            RewardedAd.load(activity, adUnitId, AdRequest.Builder().build(),
                object : RewardedAdLoadCallback() {
                    override fun onAdLoaded(ad: RewardedAd) {
                        Log.d(TAG, "onAdLoaded: Rewarded ad loaded successfully")
                        dismissDialog(dialog)
                        mAd = ad
                        displayAd(ad)
                    }
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        Log.e(TAG, "onAdFailedToLoad: error code=${error.code}, message=${error.message}")
                        dismissDialog(dialog)
                        onSkipped()
                    }
                })
        }
    }
}
