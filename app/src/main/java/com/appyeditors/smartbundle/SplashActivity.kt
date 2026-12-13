package com.appyeditors.smartbundle

import android.animation.ObjectAnimator
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.LayoutInflater
import android.view.WindowManager
import android.view.animation.LinearInterpolator
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.config.RemoteConfigs
import com.appyeditors.smartbundle.ads.managers.AppOpenSplashManager
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
import com.appyeditors.smartbundle.databinding.ActivitySplashBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.intro.IntroInfoOneActivity
import com.google.android.gms.ads.MobileAds
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : BaseActivity() {

    private val TAG = "SplashActivity"
    private lateinit var binding: ActivitySplashBinding

    // State flags
    private var hasNavigated = false
    private var isAdLoaded = false
    private var retryCount = 0
    private val maxRetries = 3

    // Loading dialog shown while waiting for ad
    private var loadingDialog: Dialog? = null

    // Splash scope — cancelled in onDestroy
    private val splashScope = CoroutineScope(Dispatchers.Main)

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GlobalVariables.isItANewUser = isNewUser()

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        if (!GlobalVariables.isItANewUser)
            AdManager.displayAd(
                context = this,
                adLayout = findViewById(R.id.adBanner),
                parentLayout = findViewById(R.id.ad_container),
                loadingText = findViewById(R.id.adNativeText),
                adItem = GlobalVariables.adsConfig.splashNative
            )

        // Back press disabled on splash
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() { /* blocked */
            }
        })

        initLoadingDialog()

        // Animated progress bar
        ObjectAnimator.ofInt(binding.progressBar, "progress", 0, 100).apply {
            duration = GlobalVariables.extraConfig.splashLoadingTimerMs
            interpolator = LinearInterpolator()
            start()
        }

        splashScope.launch {
            // Start Firebase RC fetch immediately
            launch { delay(500); fetchRemoteConfigWithRetry() }

            // Wait for the splash timer to complete
            delay(GlobalVariables.extraConfig.splashLoadingTimerMs)
            onSplashTimerComplete()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        loadingDialog?.dismiss()
        splashScope.cancel()
    }

    // ── Remote Config ─────────────────────────────────────────────────────────

    private fun fetchRemoteConfigWithRetry() {
        if (!isInternetAvailable()) {
            Log.d(TAG, "No internet — using default config")
            initializeSplashSequence()
            return
        }
        try {
            FirebaseApp.getInstance()
            RemoteConfigs().fetchAll(
                onSuccess = {
                    Log.d(TAG, "Remote Config fetched OK")
                    retryCount = 0
                    initializeSplashSequence()
                },
                onFailure = { error ->
                    Log.e(TAG, "Remote Config fetch failed: $error")
                    handleFetchFailure(error)
                }
            )
        } catch (e: Exception) {
            Log.e(TAG, "Firebase error: ${e.message}", e)
            handleFetchFailure(e.message ?: "unknown")
        }
    }

    private fun handleFetchFailure(error: String) {
        if (error.contains("Firebase Installations") && retryCount < maxRetries) {
            retryCount++
            Log.d(TAG, "Retrying RC fetch attempt $retryCount/$maxRetries")
            splashScope.launch {
                delay(1000L * retryCount)
                fetchRemoteConfigWithRetry()
            }
        } else {
            Log.e(TAG, "Max retries reached — proceeding with defaults")
            initializeSplashSequence()
        }
    }

    // ── Consent + SDK Init ────────────────────────────────────────────────────

    private fun initializeSplashSequence() {
        if (isFinishing || isDestroyed || hasNavigated) return
        if (checkForceUpdate()) return

        gatherConsent()
    }

    private fun gatherConsent() {
        val params = ConsentRequestParameters.Builder()
            .setTagForUnderAgeOfConsent(false)
            .build()

        val consentInfo = UserMessagingPlatform.getConsentInformation(this)
        consentInfo.requestConsentInfoUpdate(
            this, params,
            {
                if (consentInfo.isConsentFormAvailable) {
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(this) { formError ->
                        if (formError != null) Log.e(
                            TAG,
                            "Consent form error: ${formError.message}"
                        )
                        // After consent (or if not needed) — init MobileAds
                        if (consentInfo.canRequestAds()) initializeMobileAds()
                    }
                } else {
                    initializeMobileAds()
                }
            },
            { requestError ->
                Log.e(TAG, "Consent request error: ${requestError.message}")
                initializeMobileAds()   // Fallback — try to show ads anyway
            }
        )
    }

    private fun initializeMobileAds() {
        if (isFinishing || isDestroyed) return
        MobileAds.initialize(this) {
            Log.d(TAG, "MobileAds SDK initialized")
            // Pre‑load general interstitial for in‑app use
            if (GlobalVariables.adsConfig.homeInter.isAdEnable) {
                InterstitialManager.preload(applicationContext, GlobalVariables.adsConfig.homeInter.adId)
            }
            // Pre‑load rewarded ads
            RewardedAdManager.preload(applicationContext, GlobalVariables.adsConfig.fourGRewarded.adId)
            // Now load the splash ad in background
            loadSplashAdInBackground()
        }
    }

    // ── Splash Ad Loading ─────────────────────────────────────────────────────

    private fun loadSplashAdInBackground() {
        if (!GlobalVariables.extraConfig.showAds || !isInternetAvailable()) return

        when (GlobalVariables.extraConfig.splashAdType) {
            1, 2 -> {
                val splashAppOpen = GlobalVariables.adsConfig.splashAppOpen
                if (!splashAppOpen.isAdEnable) {
                    Log.d(TAG, "Splash app open ad disabled via RemoteAdsConfig")
                    return
                }
                Log.d(TAG, "Loading splash app open ad")
                AppOpenSplashManager.loadSplashAd(
                    activity = this,
                    adUnitId = splashAppOpen.adId,
                    onLoaded = {
                        Log.d(TAG, "Splash app open ad loaded")
                        isAdLoaded = true
                    },
                    onFailed = {
                        Log.d(TAG, "Splash app open ad failed")
                        isAdLoaded = false
                    }
                )
            }

            else -> {
                Log.d(TAG, "Splash ad disabled (splashAdType=${GlobalVariables.extraConfig.splashAdType})")
            }
        }
    }

    // ── Timer Complete ────────────────────────────────────────────────────────

    private fun onSplashTimerComplete() {
        if (isFinishing || isDestroyed || hasNavigated) return

        if (!GlobalVariables.extraConfig.showAds || GlobalVariables.extraConfig.splashAdType == 0 || !isInternetAvailable()) {
            navigateToNext(); return
        }

        if (isAdLoaded && AppOpenSplashManager.isSplashAdReady()) {
            loadingDialog?.dismiss()
            showLoadedSplashAd()
            return
        }

        // Show loading dialog for up to 3s waiting for the ad
        try {
            loadingDialog?.show()
        } catch (e: Exception) {
            Log.e(TAG, "Dialog error: ${e.message}")
        }

        Handler(Looper.getMainLooper()).postDelayed({
            if (isFinishing || isDestroyed || hasNavigated) return@postDelayed
            loadingDialog?.dismiss()
            if (isAdLoaded && AppOpenSplashManager.isSplashAdReady()) {
                showLoadedSplashAd()
            } else {
                Log.d(TAG, "Ad not ready after timeout — navigating")
                navigateToNext()
            }
        }, 3_000L)
    }

    private fun showLoadedSplashAd() {
        if (isFinishing || isDestroyed || hasNavigated) return
        val shown = AppOpenSplashManager.showLoadedSplashAd(this) {
            navigateToNext()
        }
        if (!shown) navigateToNext()
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    private fun navigateToNext() {
        if (isFinishing || isDestroyed || hasNavigated) return
        hasNavigated = true
        loadingDialog?.dismiss()

        val dest = if (GlobalVariables.isItANewUser) IntroInfoOneActivity::class.java
        else com.appyeditors.smartbundle.ui.intro.GetStartedActivity::class.java

        startActivity(Intent(this, dest))
        finish()
    }

    // ── Force Update ──────────────────────────────────────────────────────────

    private fun checkForceUpdate(): Boolean {
        return try {
            val pkgInfo = packageManager.getPackageInfo(packageName, 0)
            val current = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P)
                pkgInfo.longVersionCode.toInt() else @Suppress("DEPRECATION") pkgInfo.versionCode
            if (current < GlobalVariables.extraConfig.forceUpdateVersionCode) {
                showUpdateDialog(); true
            } else false
        } catch (e: Exception) {
            Log.e(TAG, "Force update check error: ${e.message}")
            false
        }
    }

    private fun showUpdateDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.update_required))
            .setMessage(getString(R.string.update_message))
            .setCancelable(false)
            .setPositiveButton(getString(R.string.update)) { _, _ ->
                startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        android.net.Uri.parse("market://details?id=$packageName")
                    )
                )
            }
            .show()
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private fun initLoadingDialog() {
        try {
            val view = LayoutInflater.from(this).inflate(R.layout.dialog_ad_loading, null)
            loadingDialog = Dialog(this).apply {
                setContentView(view)
                setCancelable(false)
                window?.setBackgroundDrawableResource(android.R.color.transparent)
                window?.setLayout(
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.WRAP_CONTENT
                )
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to build loading dialog: ${e.message}")
        }
    }

    private fun isNewUser(): Boolean {
        val prefs = getSharedPreferences("app_pref", MODE_PRIVATE)
        val first = prefs.getBoolean("isFirstLaunch", true)
        if (first) prefs.edit().putBoolean("isFirstLaunch", false).apply()
        return first
    }

    private fun isInternetAvailable(): Boolean {
        return try {
            val cm =
                getSystemService(android.content.Context.CONNECTIVITY_SERVICE) as android.net.ConnectivityManager
            val info = cm.activeNetworkInfo
            info != null && info.isConnected
        } catch (e: Exception) {
            false
        }
    }
}