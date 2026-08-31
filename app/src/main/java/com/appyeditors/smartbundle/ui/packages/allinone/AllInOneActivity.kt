package com.appyeditors.smartbundle.ui.packages.allinone

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.fbAds.FbAdmanager
import com.facebook.ads.NativeAdLayout
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivityAllMainBinding
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable

class AllInOneActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAllMainBinding
    private lateinit var pagerViewAdapter: AllinOnePagerViewAdapter

//    var fbAdmanager: FbAdmanager? = null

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
                adType = 5,
                bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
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
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}
