package com.appyeditors.smartbundle.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class UtilSharedPrefereces {

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    public UtilSharedPrefereces(Context context) {

        sharedPreferences= context.getSharedPreferences("Pref",Context.MODE_PRIVATE);
        editor= sharedPreferences.edit();
    }


    public String getAdsNetwork() {
        return sharedPreferences.getString("adsNetwork","2");
    }
    public void setAdsNetwork(String value){
        editor.putString("adsNetwork",value);
        editor.apply();
    }

    public boolean isInterstitialActive() {
        return sharedPreferences.getBoolean("isHomeInterstitialActive",true);
    }
    public void setInterstitialActive(Boolean bool){
        editor.putBoolean("isHomeInterstitialActive",bool);
        editor.apply();
    }
    public boolean isBannerActive() {
        return sharedPreferences.getBoolean("isBannerActive",true);
    }
    public void setBannerActive(Boolean bool){
        editor.putBoolean("isBannerActive",bool);
        editor.apply();
    }
    public boolean isHomeNativeActive() {
        return sharedPreferences.getBoolean("isHomeNativeActive",true);
    }
    public void setHomeNativeActive(Boolean bool){
        editor.putBoolean("isHomeNativeActive",bool);
        editor.apply();
    }

    public boolean isAppOpenActive() {
        return sharedPreferences.getBoolean("isAppOpenActive",true);
    }
    public void setAppOpenActive(Boolean bool){
        editor.putBoolean("isAppOpenActive",bool);
        editor.apply();
    }

    public void setCanShowDisclaimer(boolean b) {
        editor.putBoolean("disclaimer",b);
        editor.apply();
    }
    public boolean canShowDislaimer(){
        return sharedPreferences.getBoolean("disclaimer",true);
    }
}


