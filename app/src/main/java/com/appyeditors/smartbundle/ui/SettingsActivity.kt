package com.appyeditors.smartbundle.ui

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ActivitySettingsBinding
import com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding.OnBoardingScreenActivity
import com.appyeditors.smartbundle.ui.devicecodes.ui.tip.TipsActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var prefs: SharedPreferences
    private val PREF_DARK_MODE = "dark_mode_enabled"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences("app_settings", MODE_PRIVATE)
        val isDarkMode = prefs.getBoolean(PREF_DARK_MODE, false)
        binding.switchDarkMode.isChecked = isDarkMode

        binding.btnBack.setOnClickListener {
            finish()
        }

        // App Language
        binding.btnAppLanguage.setOnClickListener {
            startActivity(Intent(this, LanguageActivity::class.java))
        }

        // Dark Mode Toggle
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean(PREF_DARK_MODE, isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
        binding.btnDarkMode.setOnClickListener {
            binding.switchDarkMode.isChecked = !binding.switchDarkMode.isChecked
        }

        // Remove Ad
        binding.btnRemoveAd.setOnClickListener {
            Toast.makeText(this, "Ad-Free version coming soon!", Toast.LENGTH_SHORT).show()
        }

        // How to use
        binding.btnHowToUse.setOnClickListener {
            startActivity(Intent(this, TipsActivity::class.java))
        }

        // Privacy Policy
        binding.btnPrivacyPolicy.setOnClickListener {
            startActivity(Intent(this, PrivacyPolicyPageActivity::class.java))
        }

        // Share
        binding.btnShare.setOnClickListener {
            shareApp()
        }

        // Rate us
        binding.btnRateUs.setOnClickListener {
            rateUs()
        }
    }

    private fun rateUs() {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$packageName"))
            startActivity(intent)
        } catch (e: Exception) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$packageName"))
            startActivity(intent)
        }
    }

    private fun shareApp() {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name))
            putExtra(
                Intent.EXTRA_TEXT,
                "Check out this app:\nhttps://play.google.com/store/apps/details?id=$packageName"
            )
        }
        startActivity(Intent.createChooser(shareIntent, "Share via"))
    }
}
