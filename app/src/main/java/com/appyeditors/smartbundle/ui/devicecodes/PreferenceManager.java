package com.appyeditors.smartbundle.ui.devicecodes;

import android.content.Context;
import android.content.SharedPreferences;

import org.jetbrains.annotations.NotNull;

public class PreferenceManager {

    private static final String PREF_NAME = "AppSettings";
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public PreferenceManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }


    public void setOnBoardingActive(boolean b) {
        editor.putBoolean("onboarding", b);
        editor.apply();
    }
    public boolean isOnBoardingActive(){
        return sharedPreferences.getBoolean("onboarding", true);
    }
}

