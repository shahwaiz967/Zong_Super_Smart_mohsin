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
        currentSelectedLang = prefs.getString(PREF_SELECTED_LANG, "English") ?: "English"

        setupSelectionState(currentSelectedLang)

        // Item Click Listeners
        binding.itemChinese.setOnClickListener { selectLanguage("Chinese") }
        binding.itemEnglish.setOnClickListener { selectLanguage("English") }
        binding.itemHindi.setOnClickListener { selectLanguage("Hindi") }
        binding.itemItalian.setOnClickListener { selectLanguage("Italian") }
        binding.itemIndonesian.setOnClickListener { selectLanguage("Indonesian") }
        binding.itemJapanese.setOnClickListener { selectLanguage("Japanese") }
        binding.itemKorean.setOnClickListener { selectLanguage("Korean") }
        binding.itemMalay.setOnClickListener { selectLanguage("Malay") }
        binding.itemVietnamese.setOnClickListener { selectLanguage("Vietnamese") }
        binding.itemSpanish.setOnClickListener { selectLanguage("Spanish") }

        // Apply Button
        binding.btnApply.setOnClickListener {
            prefs.edit().putString(PREF_SELECTED_LANG, currentSelectedLang).apply()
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
            Triple(binding.itemChinese, binding.rbChinese, "Chinese"),
            Triple(binding.itemEnglish, binding.rbEnglish, "English"),
            Triple(binding.itemHindi, binding.rbHindi, "Hindi"),
            Triple(binding.itemItalian, binding.rbItalian, "Italian"),
            Triple(binding.itemIndonesian, binding.rbIndonesian, "Indonesian"),
            Triple(binding.itemJapanese, binding.rbJapanese, "Japanese"),
            Triple(binding.itemKorean, binding.rbKorean, "Korean"),
            Triple(binding.itemMalay, binding.rbMalay, "Malay"),
            Triple(binding.itemVietnamese, binding.rbVietnamese, "Vietnamese"),
            Triple(binding.itemSpanish, binding.rbSpanish, "Spanish")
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
