package com.appyeditors.smartbundle.ui

import android.content.Intent
import android.os.Bundle
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ActivityLanguageBinding
import com.appyeditors.smartbundle.utils.LocaleHelper

class LanguageActivity : BaseActivity() {

    private lateinit var binding: ActivityLanguageBinding
    private var currentSelectedLang = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load the currently saved language
        currentSelectedLang = LocaleHelper.getSavedLanguage(this)

        setupSelectionState(currentSelectedLang)

        // Item click listeners
        binding.itemEnglish.setOnClickListener { selectLanguage("en") }
        binding.itemUrdu.setOnClickListener { selectLanguage("ur") }
        binding.itemArabic.setOnClickListener { selectLanguage("ar") }

        // Apply button — save locale and restart whole app
        binding.btnApply.setOnClickListener {
            LocaleHelper.setLocale(this, currentSelectedLang)
            // Restart the entire back-stack so all activities recreate with the new locale
            val intent = Intent(this, HomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }
    }

    private fun selectLanguage(lang: String) {
        currentSelectedLang = lang
        setupSelectionState(lang)
    }

    private fun setupSelectionState(selected: String) {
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
