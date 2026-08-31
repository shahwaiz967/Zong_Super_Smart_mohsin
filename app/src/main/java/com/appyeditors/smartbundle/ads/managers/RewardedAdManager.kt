package com.appyeditors.smartbundle.ads.managers

import android.app.Activity
import android.util.Log
import com.appyeditors.smartbundle.ads.config.GlobalVariables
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
        if (mAd != null || adUnitId.isEmpty()) return
        RewardedAd.load(context, adUnitId, AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    mAd = ad
                    Log.d(TAG, "Rewarded ad pre‑loaded")
                }
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.d(TAG, "Rewarded pre‑load failed: ${error.message}")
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
        if (!GlobalVariables.showAds || remoteFlag == 0) {
            onRewarded()   // Ads disabled globally → treat as rewarded
            return
        }

        var userEarned = false

        fun displayAd(ad: RewardedAd) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdShowedFullScreenContent() {
                    Log.d(TAG, "Rewarded ad showing")
                }
                override fun onAdDismissedFullScreenContent() {
                    mAd = null
                    preload(activity.applicationContext, adUnitId)
                    if (userEarned) onRewarded() else onSkipped()
                }
                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    mAd = null
                    preload(activity.applicationContext, adUnitId)
                    onSkipped()
                }
            }
            ad.show(activity) { _ ->
                // RewardItem received → user completed the ad
                userEarned = true
            }
        }

        if (mAd != null) {
            displayAd(mAd!!)
        } else {
            Log.d(TAG, "Loading rewarded ad on demand…")
            RewardedAd.load(activity, adUnitId, AdRequest.Builder().build(),
                object : RewardedAdLoadCallback() {
                    override fun onAdLoaded(ad: RewardedAd) {
                        mAd = ad
                        displayAd(ad)
                    }
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        Log.e(TAG, "Load failed: ${error.message}")
                        onSkipped()
                    }
                })
        }
    }
}
