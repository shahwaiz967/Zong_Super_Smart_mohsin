package com.appyeditors.smartbundle.ui.packages.sms

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityAllMainBinding
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable

class SmsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAllMainBinding
    private lateinit var pagerViewAdapter: SmsPagerViewAdapter
    private var currentTab = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAllMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        if (GlobalVariables.bannerAdType.isAdAvailable)
            AdManager.displayBannerAd(
                context = this,
                adLayout = binding.adNative,
                parentLayout = binding.nativeAd,
                loadingText = binding.adNativeText,
                adType = if (GlobalVariables.bannerAdType == 1) 2 else 5,
                bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
            )



        binding.back.setOnClickListener { finish() }
        binding.title.text = "SMS Offers"

        pagerViewAdapter = SmsPagerViewAdapter(supportFragmentManager).apply {
            AddFragment(SmsDaily(), "Daily")
            AddFragment(SmsWeekly(), "Weekly")
            AddFragment(SmsMonthly(), "Monthly")
        }

        binding.viewPager.adapter = pagerViewAdapter
        binding.tabs.setupWithViewPager(binding.viewPager)

        // ── Interstitial on tab switch ────────────────────────────────────────
        binding.tabs.addOnTabSelectedListener(object :
            com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                val newTab = tab?.position ?: 0
                if (newTab != currentTab) {
                    Log.d("SmsActivity", "Tab switched from $currentTab to $newTab")
                    currentTab = newTab
                    if (GlobalVariables.interstitialOnTabSwitch == 1) {
                        InterstitialManager.show(
                            activity = this@SmsActivity,
                            adUnitId = GlobalVariables.interstitialId,
                            remoteFlag = GlobalVariables.interstitialOnTabSwitch
                        )
                    }
                }
            }

            override fun onTabUnselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
            override fun onTabReselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
        })
    }

    override fun onBackPressed() {
        finish()
    }
}
