package com.appyeditors.smartbundle.ads


import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.graphics.Rect
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.ads.mediation.admob.AdMobAdapter
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.config.AdItem
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.DialogAdBinding


object AdManager {

    private var bannerAd: AdView? = null
    private var nativeAd: NativeAd? = null
    private var interstitialAd: InterstitialAd? = null

    var interstitialAdShowing = false

    private var lastAdTime: Long = 0


    // Display ad directly from a Remote Config AdItem
    fun displayAd(
        context: Context,
        adLayout: FrameLayout,
        parentLayout: ConstraintLayout,
        loadingText: TextView?,
        adItem: AdItem
    ) {
        if (!GlobalVariables.extraConfig.showAds || !adItem.isAdEnable || adItem.adSize == 0) {
            parentLayout.visibility = View.GONE
            return
        }
        displayBannerAd(
            context = context,
            adLayout = adLayout,
            parentLayout = parentLayout,
            loadingText = loadingText,
            adType = adItem.adSize,
            bannerId = adItem.adId,
            nativeId = adItem.adId
        )
    }

    // Display different types of ads
    fun displayBannerAd(
        context: Context,
        adLayout: FrameLayout,
        parentLayout: ConstraintLayout,
        loadingText: TextView?,
        adType: Int,
        bannerId: String,
        nativeId: String
    ) {

        Log.d("AdManager", "displayBannerAd: Type: $adType")
        parentLayout.visibility = View.VISIBLE
        when (adType) {
            1 -> loadBanner(context, adLayout, loadingText, bannerId)
            2 -> loadCollapsibleBanner(
                context,
                adLayout,
                parentLayout,
                "top",
                bannerId,
                loadingText
            )

            3 -> loadCollapsibleBanner(
                context,
                adLayout,
                parentLayout,
                "bottom",
                bannerId,
                loadingText
            )

            4 -> {
                //adLayout.minimumHeight = noMediaNativeHeight(context)
                val safeText4 = loadingText ?: TextView(context)
                loadNativeAdNoMedia(context, adLayout, safeText4, nativeId)
            }

            5 -> {
               // adLayout.minimumHeight = mediaNativeHeight(context)
                val safeText5 = loadingText ?: TextView(context)
                loadNativeAdWithMedia(context, adLayout, safeText5, nativeId)
            }

            else -> parentLayout.visibility = View.GONE
        }
    }

    fun noMediaNativeHeight(context: Context): Int {
        return context.resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._80sdp)
    }

    fun mediaNativeHeight(context: Context): Int {
        return context.resources.getDimensionPixelSize(com.intuit.sdp.R.dimen._200sdp)
    }

    // Native ad without media
    private fun loadNativeAdNoMedia(
        context: Context,
        container: FrameLayout,
        loadingText: TextView,
        nativeId: String
    ) {
        val adUnitId = nativeId.ifBlank { GlobalVariables.nativeId }

        val builder = AdLoader.Builder(context, adUnitId)
        builder.forNativeAd { ad ->
            nativeAd?.destroy()
            nativeAd = ad

            val adView = LayoutInflater.from(context)
                .inflate(R.layout.template_nativead_two, null, false) as NativeAdView

            setupNativeAdStyling(context, adView)
            populateNativeAd(ad, adView, hasMedia = false)

            container.removeAllViews()
            container.addView(adView)
        }

        val adLoader = builder.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                Log.d("AD_ERROR", error.message)
            }

            override fun onAdLoaded() {
                hideLoadingText(context, loadingText)
            }
        }).build()

        adLoader.loadAd(AdRequest.Builder().build())
    }

    // Native ad with media
    private fun loadNativeAdWithMedia(
        context: Context,
        container: FrameLayout,
        loadingText: TextView,
        nativeId: String
    ) {
        val adUnitId = nativeId.ifBlank { GlobalVariables.nativeId }

        val builder = AdLoader.Builder(context, adUnitId)
        builder.forNativeAd { ad ->
            nativeAd?.destroy()
            nativeAd = ad

            val adView = LayoutInflater.from(context)
                .inflate(R.layout.template_nativead_one, null, false) as NativeAdView

            setupNativeAdStyling(context, adView)
            populateNativeAd(ad, adView, hasMedia = true)

            container.removeAllViews()
            container.addView(adView)
        }

        val adLoader = builder.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                Log.d("AD_ERROR", error.message)
            }

            override fun onAdLoaded() {
                hideLoadingText(context, loadingText)
            }
        }).build()

        adLoader.loadAd(AdRequest.Builder().build())
    }

    // Setup native ad styling
    private fun setupNativeAdStyling(context: Context, adView: NativeAdView) {
        adView.background = context.getDrawable(R.drawable.bg_native)
    }

    // Populate native ad data
    private fun populateNativeAd(nativeAd: NativeAd, adView: NativeAdView, hasMedia: Boolean) {
        // Set view references
        adView.headlineView = adView.findViewById(R.id.ad_headline)
        adView.callToActionView = adView.findViewById(R.id.ad_call_to_action)
        adView.iconView = adView.findViewById(R.id.ad_app_icon)
        adView.starRatingView = adView.findViewById(R.id.ad_stars)
        adView.advertiserView = adView.findViewById(R.id.ad_advertiser)
        adView.bodyView = adView.findViewById(R.id.ad_body)
        adView.priceView = adView.findViewById(R.id.ad_price)
        adView.storeView = adView.findViewById(R.id.ad_store)

        if (hasMedia) {
            adView.mediaView = adView.findViewById(R.id.ad_media)
        }

        // Populate data
        (adView.headlineView as TextView).text = nativeAd.headline

        // Call to action button
        if (nativeAd.callToAction == null) {
            adView.callToActionView?.visibility = View.GONE
        } else {
            adView.callToActionView?.visibility = View.VISIBLE
            (adView.callToActionView as Button).text = nativeAd.callToAction
        }

        // App icon
        if (nativeAd.icon?.drawable != null) {
            (adView.iconView as ImageView).setImageDrawable(nativeAd.icon?.drawable)
            adView.iconView?.visibility = View.VISIBLE
        } else {
            adView.iconView?.visibility = View.GONE
        }

        // Star rating
        if (nativeAd.starRating != null) {
            (adView.starRatingView as RatingBar).rating = nativeAd.starRating!!.toFloat()
            adView.starRatingView?.visibility = View.VISIBLE
        } else {
            adView.starRatingView?.visibility = View.GONE
        }

        // Optional text fields
        setTextOrHide(adView.advertiserView, nativeAd.advertiser)
        setTextOrHide(adView.bodyView, nativeAd.body)
        setTextOrHide(adView.storeView, nativeAd.store)
        setTextOrHide(adView.priceView, nativeAd.price)

        // Media content (for ads with media)
        if (hasMedia && nativeAd.mediaContent != null) {
            adView.mediaView?.visibility = View.VISIBLE
            (adView.mediaView as MediaView).setMediaContent(nativeAd.mediaContent!!)
        } else if (hasMedia) {
            adView.mediaView?.visibility = View.GONE
        }

        adView.setNativeAd(nativeAd)
    }

    // Helper to set text or hide view
    private fun setTextOrHide(view: View?, text: String?) {
        if (!text.isNullOrEmpty()) {
            (view as TextView).text = text
            view.visibility = View.VISIBLE
        } else {
            view?.visibility = View.GONE
        }
    }

    // Load regular banner ad
    private fun loadBanner(
        context: Context,
        adLayout: FrameLayout,
        loadingText: TextView?,
        bannerId: String
    ) {
        val adUnitId = bannerId.ifBlank { GlobalVariables.bannerId }

        bannerAd = AdView(context)
        bannerAd?.adUnitId = adUnitId
        bannerAd?.setAdSize(getAdSize(context, adLayout))

        adLayout.removeAllViews()
        adLayout.addView(bannerAd)

        val adRequest = AdRequest.Builder().build()
        bannerAd?.loadAd(adRequest)
        bannerAd?.adListener = object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                Log.d("AD_ERROR", error.message)
                loadingText?.visibility = View.VISIBLE
            }

            override fun onAdLoaded() {
                hideLoadingText(context, loadingText)
            }
        }
    }

    // Load collapsible banner ad
    private fun loadCollapsibleBanner(
        context: Context,
        adLayout: FrameLayout,
        parentLayout: ConstraintLayout,
        position: String,
        bannerId: String,
        loadingText: TextView?
    ) {
        val adUnitId = bannerId.ifBlank { GlobalVariables.collapsibleBannerId }

        val adView = AdView(context)
        adView.setAdSize(getAdSize(context, adLayout))
        adView.adUnitId = adUnitId

        val extras = Bundle()
        extras.putString("collapsible", position)
        val adRequest = AdRequest.Builder()
            .addNetworkExtrasBundle(AdMobAdapter::class.java, extras)
            .build()

        adView.loadAd(adRequest)
        adLayout.addView(adView)

        adView.adListener = object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                Log.d("AD_ERROR", error.message)
                parentLayout.visibility = View.GONE
            }

            override fun onAdLoaded() {
                hideLoadingText(context, loadingText)
            }
        }
    }


    // Hide loading text based on context
    private fun hideLoadingText(context: Context, loadingText: TextView?) {
        loadingText?.visibility = View.GONE
    }

    // Calculate ad size
    private fun getAdSize(context: Context, adContainer: FrameLayout): AdSize {
        val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val display = windowManager.defaultDisplay
        val bounds = Rect()
        display.getRectSize(bounds)

        var adWidthPixels = adContainer.width.toFloat()
        if (adWidthPixels == 0f) {
            adWidthPixels = bounds.width().toFloat()
        }

        val density = context.resources.displayMetrics.density
        val adWidth = (adWidthPixels / density).toInt()
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth)
    }

    private fun showLoadingDialog(context: Context, onComplete: () -> Unit) {
        val builder = AlertDialog.Builder(context)
        val binding = DialogAdBinding.inflate(LayoutInflater.from(context))
        builder.setView(binding.root)
        val dialog = builder.create()

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.setCancelable(false)
        dialog.show()

        Handler().postDelayed({
            if (!(context as Activity).isDestroyed) {
                dialog.dismiss()
                onComplete()
            }
        }, 1500)
    }

    fun loadInterstitialAd(context: Context) {
        if (interstitialAd != null) return

        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            context,
            GlobalVariables.interstitialId,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.d("AD_ERROR", error.message)
                    interstitialAd = null
                }

                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                }
            }
        )
    }

    private fun showInterstitial(
        context: Context,
        onAdDismissed: (FullScreenContentCallback) -> Unit
    ) {
        if (interstitialAd != null) {
            interstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdImpression() {
                    interstitialAdShowing = true
                }

                override fun onAdShowedFullScreenContent() {
                    interstitialAdShowing = true
                }

                override fun onAdDismissedFullScreenContent() {
                    interstitialAd = null
                    loadInterstitialAd(context)
                    interstitialAdShowing = false
                    onAdDismissed(this)
                }

                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    interstitialAd = null
                    interstitialAdShowing = false
                    onAdDismissed(this)
                }
            }
            interstitialAd?.show(context as Activity)
        } else {
            onAdDismissed(object : FullScreenContentCallback() {})
            loadInterstitialAd(context)
        }
    }

    fun tryShowAdWhenReady(activity: Activity, callBack: (FullScreenContentCallback) -> Unit) {
        val now = System.currentTimeMillis()
        if (interstitialAd != null && now - lastAdTime >= 30_000) {
            showInterstitial(activity) {
                callBack.invoke(it)
            }
            lastAdTime = now
        } else {
            callBack.invoke(object : FullScreenContentCallback() {})
        }
    }
}