package com.appyeditors.smartbundle.ui.packages.internet

import android.os.Bundle
import android.util.Log
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityAllMainBinding
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable

class InternetActivity : BaseActivity() {

    private lateinit var binding: ActivityAllMainBinding
    private var pagerViewAdapter: InternetPagerViewAdapter? = null
    private var currentTab = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityAllMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Collapsible banner
        AdManager.displayBannerAd(
            context = this,
            adLayout = binding.adNative,
            parentLayout = binding.nativeAd,
            loadingText = binding.adNativeText,
            adType = 3,
            bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
        )




        binding.back.setOnClickListener { finish() }
        binding.title.text = "Internet Offers"

        pagerViewAdapter = InternetPagerViewAdapter(supportFragmentManager).apply {
            AddFragment(InternetDaily(), "Daily")
            AddFragment(InternetThree(), "3 Day")
            AddFragment(InternetWeekly(), "Weekly")
            AddFragment(InternetMonthly(), "Monthly")
        }

        binding.viewPager.adapter = pagerViewAdapter
        binding.tabs.setupWithViewPager(binding.viewPager)

        // ── Interstitial on tab switch ─────────────────────────────────────────
        binding.tabs.addOnTabSelectedListener(object :
            com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                val newTab = tab?.position ?: 0
                if (newTab != currentTab) {
                    Log.d("InternetActivity", "Tab switched $currentTab → $newTab")
                    currentTab = newTab
                    if (GlobalVariables.interstitialOnTabSwitch == 1) {
                        InterstitialManager.show(
                            activity = this@InternetActivity,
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
