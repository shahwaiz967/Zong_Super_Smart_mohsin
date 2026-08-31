package com.appyeditors.smartbundle.fbAds;

import static com.appyeditors.smartbundle.utils.CreateLoadingDialogKt.createLoadingDialog;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.appyeditors.smartbundle.R;

import java.util.ArrayList;
import java.util.List;


public class FbAdmanager {
    private static Boolean isFbInterstitialLoading = false;
    private static InterstitialAd fbInterstitialAd;

    private NativeAdLayout nativeAdLayout;
    private LinearLayout adView;
    private NativeBannerAd nativeBannerAd;
    public FbAdmanager(Context context) {
        AudienceNetworkAds.initialize(context);
    }


    public void showFbBanner(Context context, String adId, LinearLayout container) {
        container.removeAllViews();
//        View loadingView = LayoutInflater.from(conte  xt).inflate(R.layout.banner_loading_content, container, false);
//        container.addView(loadingView);
        AdView adView = new AdView(
                context,
                adId != null ? adId : "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID",
                AdSize.BANNER_HEIGHT_50
        );
        container.addView(adView);
        adView.loadAd();
    }


    public void loadFbInterstitial(Activity activity, Runnable onAdClosed) {

        AlertDialog loadingDialog = createLoadingDialog(activity);
        loadingDialog.show();

        // Must be called after dialog.show()
        if (loadingDialog.getWindow() != null) {
            loadingDialog.getWindow().setLayout(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        if (fbInterstitialAd==null && !isFbInterstitialLoading ) {
                isFbInterstitialLoading=true;
                fbInterstitialAd = new InterstitialAd(activity, activity.getString(R.string.facebook_inter_id));
                InterstitialAdListener listener= new InterstitialAdListener() {
                    @Override
                    public void onInterstitialDisplayed(Ad ad) {

                    }

                    @Override
                    public void onInterstitialDismissed(Ad ad) {
                        fbInterstitialAd=null;
                        if (onAdClosed != null) onAdClosed.run();
                    }

                    @Override
                    public void onError(Ad ad, AdError adError) {
                        Log.d("admob_ads", "interstitial fb failed: "+adError.getErrorMessage());
                        fbInterstitialAd=null;
                        loadingDialog.dismiss();
                        if (onAdClosed != null) onAdClosed.run();
                    }

                    @Override
                    public void onAdLoaded(Ad ad) {
                        Log.d("admob_ads", "interstitial fb loaded: ");
                        isFbInterstitialLoading=false;
                        loadingDialog.dismiss();
                        fbInterstitialAd.show();
                    }

                    @Override
                    public void onAdClicked(Ad ad) {

                    }

                    @Override
                    public void onLoggingImpression(Ad ad) {

                    }
                };
                fbInterstitialAd.loadAd(
                        fbInterstitialAd.buildLoadAdConfig()
                                .withAdListener(listener)
                                .build());
            }else {
                Log.d("fb_ads", "Ad not ready, proceeding anyway...");
                loadingDialog.dismiss();
                if (onAdClosed != null) onAdClosed.run();
            }

    }

    public void loadFbNativeBanner(Activity context, String adId, NativeAdLayout container) {
        if (!isNetworkAvailable(context)) {
            return;
        }

        container.removeAllViews();
        nativeBannerAd = new NativeBannerAd(context, adId != null ? adId : "YOUR_PLACEMENT_ID");

        container.addView(LayoutInflater.from(context)
                .inflate(R.layout.ad_loading_content, container, false));

        NativeAdListener nativeAdListener = new NativeAdListener() {
            @Override
            public void onError(Ad ad, AdError adError) {
                Log.d("admob_ads", "native banner fb failed: " + adError.getErrorMessage());
            }

            @Override
            public void onAdLoaded(Ad ad) {
                if (nativeBannerAd == null) return;
                container.removeAllViews();
                inflateAd(context, nativeBannerAd, container);
                Log.d("admob_ads", "native banner loaded: ");
            }

            @Override
            public void onAdClicked(Ad ad) {}

            @Override
            public void onLoggingImpression(Ad ad) {}

            @Override
            public void onMediaDownloaded(Ad ad) {}
        };

        nativeBannerAd.loadAd(
                nativeBannerAd.buildLoadAdConfig()
                        .withAdListener(nativeAdListener)
                        .build()
        );
    }

    private void inflateAd(Context context, NativeBannerAd nativeBannerAd, NativeAdLayout container) {
        nativeBannerAd.unregisterView();

        nativeAdLayout = container;
        LayoutInflater inflater = LayoutInflater.from(context);
        adView = (LinearLayout) inflater.inflate(R.layout.native_banner_ad_layout, nativeAdLayout, false);
        nativeAdLayout.addView(adView);

        RelativeLayout adChoicesContainer = adView.findViewById(R.id.ad_choices_container);
        AdOptionsView adOptionsView = new AdOptionsView(context, nativeBannerAd, nativeAdLayout);
        adChoicesContainer.removeAllViews();
        adChoicesContainer.addView(adOptionsView, 0);

        TextView nativeAdTitle = adView.findViewById(R.id.native_ad_title);
        TextView nativeAdSocialContext = adView.findViewById(R.id.native_ad_social_context);
        TextView sponsoredLabel = adView.findViewById(R.id.native_ad_sponsored_label);
        MediaView nativeAdIconView = adView.findViewById(R.id.native_icon_view);
        Button nativeAdCallToAction = adView.findViewById(R.id.native_ad_call_to_action);

        nativeAdCallToAction.setText(nativeBannerAd.getAdCallToAction());
        nativeAdCallToAction.setVisibility(
                nativeBannerAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);

        nativeAdTitle.setText(nativeBannerAd.getAdvertiserName());
        nativeAdSocialContext.setText(nativeBannerAd.getAdSocialContext());
        sponsoredLabel.setText(nativeBannerAd.getSponsoredTranslation());

        List<View> clickableViews = new ArrayList<>();
        clickableViews.add(nativeAdTitle);
        clickableViews.add(nativeAdCallToAction);

        nativeBannerAd.registerViewForInteraction(adView, nativeAdIconView, clickableViews);
    }
    public boolean isNetworkAvailable(Activity context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        }

        return false;
    }

}