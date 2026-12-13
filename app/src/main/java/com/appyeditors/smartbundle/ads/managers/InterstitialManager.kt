package com.appyeditors.smartbundle.ads.managers

import android.app.Activity
import android.app.Dialog
import android.util.Log
import android.view.LayoutInflater
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

/**
 * Centralized interstitial ad manager with:
 *  - Separate Splash and In-App interstitial slots (prevents state collision)
 *  - 30‑second global cooldown (configurable via GlobalVariables)
 *  - Loading dialog during ad fetch
 *  - Pre‑load support for instant display
 *  - App‑open ad blocking (will not show when AppOpen ad is showing)
 */
object InterstitialManager {

    private var mAd: InterstitialAd? = null
    private var mSplashAd: InterstitialAd? = null
    private val TAG = "InterstitialManager"
    private var lastAdShownTime: Long = 0L
    private var lastAdUnitId: String = ""

    // ── Public API ─────────────────────────────────────────────────────────────

    fun isAdReady(): Boolean = mAd != null
    fun isSplashAdReady(): Boolean = mSplashAd != null

    /**
     * Pre‑loads an interstitial so it shows instantly on the next [show] call.
     * Safe to call multiple times — will skip if an ad is already loaded.
     */
    fun preload(context: android.content.Context, adUnitId: String) {
        if (mAd != null || adUnitId.isEmpty()) return
        lastAdUnitId = adUnitId
        InterstitialAd.load(
            context, adUnitId, AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mAd = ad
                    Log.d(TAG, "Pre‑loaded interstitial ready")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.d(TAG, "Pre‑load failed: ${error.message}")
                }
            })
    }

    /**
     * Shows an interstitial ad with a loading dialog.
     * Respects [GlobalVariables.extraConfig], and blocks
     * while [GlobalVariables.isAppOpenAdShowing] is true.
     *
     * @param adUnitId  The ad unit to load / show.
     * @param remoteFlag  Remote Config int flag (0 = disabled, 1 = enabled).
     * @param onDismissed  Called when the ad is dismissed OR skipped.
     */
    fun show(
        activity: Activity,
        adUnitId: String,
        remoteFlag: Int = 1,
        enableTimer: Boolean = true,
        onDismissed: () -> Unit = {}
    ) {
        // ── Guard checks ────────────────────────────────────────────────────────
        if (!GlobalVariables.extraConfig.showAds || remoteFlag == 0) {
            onDismissed(); return
        }
        if (GlobalVariables.isAppOpenAdShowing) {
            Log.d(TAG, "Skipping — AppOpen ad is showing")
            onDismissed(); return
        }
        if (GlobalVariables.extraConfig.enableCooldown &&
            System.currentTimeMillis() - lastAdShownTime < GlobalVariables.extraConfig.interstitialCooldownMs && enableTimer
        ) {
            Log.d(TAG, "Skipping — global cooldown active")
            onDismissed(); return
        }

        lastAdUnitId = adUnitId

        // ── Inner helper: wire callbacks and show ───────────────────────────────
        fun showReadyAd(ad: InterstitialAd) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdShowedFullScreenContent() {
                    GlobalVariables.isInterstitialShowing = true
                }

                override fun onAdDismissedFullScreenContent() {
                    mAd = null
                    if (enableTimer)
                        lastAdShownTime = System.currentTimeMillis()
                    GlobalVariables.isInterstitialShowing = false
                    preload(activity.applicationContext, adUnitId)
                    onDismissed()
                }

                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    mAd = null
                    GlobalVariables.isInterstitialShowing = false
                    preload(activity.applicationContext, adUnitId)
                    onDismissed()
                }
            }
            ad.show(activity)
        }

        val dialog = buildDialog(activity)
        showDialog(activity, dialog)

        if (mAd != null && adUnitId == lastAdUnitId) {
            // Ad already pre‑loaded — show after dialog timer
            Log.d(TAG, "Showing pre‑loaded ad")
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                dismissDialog(dialog)
                if (!activity.isFinishing && !activity.isDestroyed && mAd != null) {
                    showReadyAd(mAd!!)
                } else {
                    onDismissed()
                }
            }, GlobalVariables.extraConfig.interDialogueTimerMs)
        } else {
            // Not pre‑loaded — load now
            mAd = null
            Log.d(TAG, "Loading interstitial on demand")
            val startTime = System.currentTimeMillis()
            loadAd(activity, adUnitId) {
                val elapsed = System.currentTimeMillis() - startTime
                val remaining = GlobalVariables.extraConfig.interDialogueTimerMs - elapsed
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                    dismissDialog(dialog)
                    if (!activity.isFinishing && !activity.isDestroyed && mAd != null) {
                        showReadyAd(mAd!!)
                    } else {
                        onDismissed()
                    }
                }, remaining.coerceAtLeast(0L))
            }
        }
    }

    /**
     * Loads a splash interstitial WITHOUT auto‑showing it.
     */
    fun loadSplashAd(
        activity: Activity,
        adUnitId: String,
        onLoaded: () -> Unit,
        onFailed: () -> Unit
    ) {
        if (!GlobalVariables.extraConfig.showAds || adUnitId.isEmpty()) {
            onFailed(); return
        }

        InterstitialAd.load(
            activity, adUnitId, AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mSplashAd = ad
                    Log.d(TAG, "Splash interstitial loaded OK")
                    onLoaded()
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.e(TAG, "Splash load failed: ${error.message}")
                    mSplashAd = null
                    onFailed()
                }
            })
    }

    /**
     * Shows a pre‑loaded splash ad.
     * Guarantees [onDismissed] is called when the ad is closed or fails to show.
     */
    fun showLoadedSplashAd(activity: Activity, onDismissed: () -> Unit): Boolean {
        val ad = mSplashAd ?: return false
        mSplashAd = null // consume reference

        if (activity.isFinishing || activity.isDestroyed) {
            onDismissed()
            return false
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdShowedFullScreenContent() {
                GlobalVariables.isInterstitialShowing = true
            }

            override fun onAdDismissedFullScreenContent() {
                lastAdShownTime = System.currentTimeMillis()
                GlobalVariables.isInterstitialShowing = false
                Log.d(TAG, "Splash ad dismissed by user — navigating")
                onDismissed()
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                Log.e(TAG, "Splash ad failed to show: ${error.message}")
                GlobalVariables.isInterstitialShowing = false
                onDismissed()
            }
        }

        ad.show(activity)
        return true
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private fun loadAd(activity: Activity, adUnitId: String, onComplete: () -> Unit) {
        InterstitialAd.load(
            activity, adUnitId, AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mAd = ad; onComplete()
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mAd = null; onComplete()
                }
            })
    }

    fun buildDialog(activity: Activity): Dialog {
        return try {
            Dialog(activity).apply {
                val view = LayoutInflater.from(activity).inflate(R.layout.dialog_ad_loading, null)
                setContentView(view)
                setCancelable(false)
                window?.setBackgroundDrawableResource(android.R.color.transparent)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error building dialog: ${e.message}")
            Dialog(activity)
        }
    }

    fun showDialog(activity: Activity, dialog: Dialog) {
        try {
            if (!activity.isFinishing && !activity.isDestroyed) dialog.show()
        } catch (e: Exception) {
            Log.e(TAG, "Error showing dialog: ${e.message}")
        }
    }

    fun dismissDialog(dialog: Dialog) {
        try {
            if (dialog.isShowing) dialog.dismiss()
        } catch (e: Exception) {
            Log.e(TAG, "Error dismissing dialog: ${e.message}")
        }
    }
}
