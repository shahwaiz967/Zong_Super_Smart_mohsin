package com.appyeditors.smartbundle.ui

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ActivityLanguageBinding
import androidx.core.content.edit

class LanguageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLanguageBinding
    private lateinit var prefs: SharedPreferences
    private val PREF_SELECTED_LANG = "selected_language"
    private var currentSelectedLang = "English"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences("app_settings", MODE_PRIVATE)
        currentSelectedLang = prefs.getString(PREF_SELECTED_LANG, "en") ?: "en"

        setupSelectionState(currentSelectedLang)

        // Item Click Listeners
        binding.itemEnglish.setOnClickListener { selectLanguage("en") }
        binding.itemUrdu.setOnClickListener { selectLanguage("ur") }
        binding.itemArabic.setOnClickListener { selectLanguage("ar") }

        // Apply Button
        binding.btnApply.setOnClickListener {
            prefs.edit { putString(PREF_SELECTED_LANG, currentSelectedLang) }
            Toast.makeText(this, "Language set to $currentSelectedLang", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun selectLanguage(lang: String) {
        currentSelectedLang = lang
        setupSelectionState(lang)
    }

    private fun setupSelectionState(selected: String) {
        // Reset all radio buttons and item backgrounds
        val items = listOf(
            Triple(binding.itemEnglish, binding.rbEnglish, "en"),
            Triple(binding.itemArabic, binding.rbArabic, "ar"),
            Triple(binding.itemUrdu, binding.rbUrdu, "ur"),
        )

        for (item in items) {
            val isSelected = item.third.equals(selected, ignoreCase = true)
            item.second.isChecked = isSelected
            if (isSelected) {
                item.first.setBackgroundResource(R.drawable.bg_language_item_selected)
            } else {
                item.first.setBackgroundResource(R.drawable.bg_language_item)
            }
        }
    }
}
