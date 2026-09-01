package com.appyeditors.smartbundle.utils

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocaleHelper {

    const val PREF_NAME = "app_settings"
    const val PREF_LANG = "selected_language"

    /**
     * Apply the saved locale to [context].
     * Call this from [attachBaseContext] in every Activity.
     */
    fun applyLocale(context: Context): Context {
        val lang = getSavedLanguage(context)
        return wrap(context, lang)
    }

    /**
     * Save [lang] (e.g. "en", "ar", "ur") and return a new
     * context wrapped with that locale so the caller can use it
     * immediately if needed.
     */
    fun setLocale(context: Context, lang: String): Context {
        saveLanguage(context, lang)
        return wrap(context, lang)
    }

    fun getSavedLanguage(context: Context): String =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(PREF_LANG, "en") ?: "en"

    private fun saveLanguage(context: Context, lang: String) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(PREF_LANG, lang)
            .apply()

    private fun wrap(context: Context, lang: String): Context {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }
}
