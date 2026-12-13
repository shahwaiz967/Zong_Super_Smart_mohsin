package com.appyeditors.smartbundle.ui.fourg.Activities

import android.os.Bundle
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager.displayAd
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivityBoardingBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.MainAdapters.ImageSliderAdapter
import com.appyeditors.smartbundle.ui.fourg.utils.SharedPrefObj

class BoardingActivity : BaseActivity() {

    private lateinit var mViewPager: ViewPager
    lateinit var binding: ActivityBoardingBinding

    private val images = intArrayOf(
        R.drawable.screen_one,
        R.drawable.screen_two,
        R.drawable.screen_three,
        R.drawable.screen_four
    )
    private lateinit var mViewPagerAdapter: ImageSliderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBoardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayAd(
            context = this,
            adLayout = findViewById(R.id.adNative),
            parentLayout = findViewById(R.id.nativeAd),
            loadingText = findViewById(R.id.adNativeText),
            adItem = GlobalVariables.adsConfig.fourGBoardingAd
        )

        binding.doneBtn.setOnClickListener {
            val nextItem = mViewPager.currentItem + 1
            if (nextItem < mViewPagerAdapter.count) {
                mViewPager.currentItem = nextItem
            } else {
                SharedPrefObj.saveAuthToken(this@BoardingActivity, "UserRegistered")
                finish()
            }
        }

        binding.skipBtn.setOnClickListener {
            SharedPrefObj.saveAuthToken(this@BoardingActivity, "UserRegistered")
            finish()
        }

        mViewPager = findViewById(R.id.viewPager)
        mViewPagerAdapter = ImageSliderAdapter(this, images)
        mViewPager.adapter = mViewPagerAdapter
        binding.dotsIndicator.attachTo(mViewPager)

        updateStepContent(0)

        mViewPager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
            override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}

            override fun onPageSelected(position: Int) {
                updateStepContent(position)
            }

            override fun onPageScrollStateChanged(state: Int) {}
        })
    }

    private fun updateStepContent(position: Int) {
        binding.descriptionTxt.text = when (position) {
            0 -> "Click On 4G LTE Settings On The Dashboard To Open Network Settings"
            1 -> "Select LTE Only From The List Of Available Option Of Other Network Type"
            2 -> "Select Phone 0 For ( Sim 1) And Phone 1 For (Sim 2) From Dropdown"
            3 -> "Click On Data Usage Screen To See Usage Of Your Network"
            else -> "Click On 4G LTE Settings On The Dashboard To Open Network Settings"
        }

        val nextBtnText = binding.root.findViewById<TextView>(R.id.nextBtnText)
        if (position == images.size - 1) {
            nextBtnText?.text = "Done"
        } else {
            nextBtnText?.text = "Next"
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}
