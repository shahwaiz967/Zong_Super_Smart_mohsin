package com.appyeditors.smartbundle.ads;

import android.app.Activity;
import android.content.Context;

import com.google.android.gms.ads.FullScreenContentCallback;
import com.appyeditors.smartbundle.utils.UtilSharedPrefereces;

import kotlin.Unit;


public class AdmobAds {

    Context context;
    UtilSharedPrefereces pref;

    public AdmobAds(Context context) {
        this.context = context;
        pref = new UtilSharedPrefereces(context);

    }



    public void show_Interstitial_admob(Activity activity, FullScreenContentCallback callback) {
        AdManager.INSTANCE.tryShowAdWhenReady(activity, fullScreenContentCallback -> {
            // Here you can use the fullScreenContentCallback provided by the Kotlin function
            // or use your original callback parameter

            if (callback != null) {
                // Copy the callbacks from the provided callback to your callback
                callback.onAdDismissedFullScreenContent();
                // Add other callback methods if needed:
                // callback.onAdFailedToShowFullScreenContent(adError);
                // callback.onAdShowedFullScreenContent();
            }

            return Unit.INSTANCE;
        });
    }



}
