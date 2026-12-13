package com.appyeditors.smartbundle.ui.packages.allinone

import android.os.Bundle
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.fbAds.FbAdmanager
import com.facebook.ads.NativeAdLayout
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityAllMainBinding
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable
import com.google.android.material.tabs.TabLayout

class AllInOneActivity : BaseActivity() {

    private lateinit var binding: ActivityAllMainBinding
    private lateinit var pagerViewAdapter: AllinOnePagerViewAdapter

//    var fbAdmanager: FbAdmanager? = null

    private var adCounter = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAllMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
          insets
        }

        if (GlobalVariables.bannerAdType.isAdAvailable)
            AdManager.displayAd(
                context = this,
                adLayout = binding.adNative,
                parentLayout = binding.nativeAd,
                loadingText = binding.adNativeText,
                adItem = GlobalVariables.adsConfig.allInOneBanner
            )


        binding.back.setOnClickListener {
            finish()
        }

        binding.title.text = "Call Offers"

        pagerViewAdapter = AllinOnePagerViewAdapter(supportFragmentManager)

        pagerViewAdapter.AddFragment(AllInOneDaily(), "Daily")
        pagerViewAdapter.AddFragment(AllInOneThree(), "3 Day")
        pagerViewAdapter.AddFragment(AllInOneWeekly(), "Weekly")
        pagerViewAdapter.AddFragment(AllInOneMonthly(), "Monthly")

        binding.viewPager.adapter = pagerViewAdapter
        binding.tabs.setupWithViewPager(binding.viewPager)
        binding.tabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(p0: TabLayout.Tab?) {
                if (adCounter % 4 == 0) {
                    val tabInter = GlobalVariables.adsConfig.allInOneTabInter
                    InterstitialManager.show(
                        activity = this@AllInOneActivity,
                        adUnitId = tabInter.adId,
                        remoteFlag = if (tabInter.isAdEnable) 1 else 0,
                        enableTimer = false
                    ) {

                    }
                }
                adCounter++
            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {
            }

            override fun onTabReselected(p0: TabLayout.Tab?) {
            }
        })
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}
