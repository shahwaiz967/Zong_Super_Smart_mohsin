package com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.View
import android.widget.TextView
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager.widget.ViewPager
import com.appyeditors.smartbundle.ui.devicecodes.MainActivity
import androidx.core.graphics.toColorInt
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
//import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.databinding.ActivityOnboardingKotlinBinding
import com.appyeditors.smartbundle.ui.BaseActivity

class OnBoardingScreenActivity : BaseActivity(), OnNextButtonClickListener {
    lateinit var binding: ActivityOnboardingKotlinBinding
    private lateinit var onboardingAdapter: OnboardingAdapter
    lateinit var fragments: List<Fragment>
    private var isScreenFocusedOnce = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding =
            ActivityOnboardingKotlinBinding.inflate(layoutInflater).also { setContentView(it.root) }
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        AdManager.displayBannerAd(
            context = this,
            adLayout = binding.adNative,
            parentLayout = binding.nativeAd,
            loadingText = binding.adNativeText,
            adType =3,
            bannerId = GlobalVariables.collapsibleBannerId, nativeId = ""
        )



        fragments = listOf(
            OnboardingFragment1(),
            OnboardingFragment2(),
            OnboardingFragment4()
        )


        onboardingAdapter = OnboardingAdapter(supportFragmentManager, fragments)
        binding.viewPager.adapter = onboardingAdapter

        binding.viewPager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
            override fun onPageScrolled(position: Int, offset: Float, offsetPixels: Int) {}
            override fun onPageSelected(position: Int) {
//                addBottomDots(position)
                if (position == 2) {
//                    binding.dotsLayout.visibility = View.INVISIBLE
                } else {
//                    binding.dotsLayout.visibility = View.INVISIBLE
                }
            }

            override fun onPageScrollStateChanged(state: Int) {}
        })

//        addBottomDots(0) // Initialize dots
    }

//    private fun addBottomDots(currentPage: Int) {
//        val dots = arrayOfNulls<TextView>(fragments.size) // Four fragments
////        binding.dotsLayout.removeAllViews()
//
//        for (i in dots.indices) {
//            dots[i] = TextView(this).apply {
//                text = Html.fromHtml("&#8226;")
//                textSize = 35f
//                setTextColor("#e1e1e1".toColorInt())
//            }
//            binding.dotsLayout.addView(dots[i])
//        }
//
//        if (dots.isNotEmpty()) {
//            dots[currentPage]?.setTextColor("#f67805".toColorInt())
//        }
//    }

    override fun onNextClicked(currentPosition: Int) {
        Log.i("currentPos", "pos : $currentPosition")
        if (currentPosition < onboardingAdapter.count - 1) {
            binding.viewPager.currentItem = currentPosition + 1
        }
        if (currentPosition == 3) {
                    val mIntent = Intent(this, MainActivity::class.java)
                    mIntent.putExtra("fromLanguage", true)
                    startActivity(mIntent)
                    finish()

        }
    }



    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            if (!isScreenFocusedOnce) {
                isScreenFocusedOnce = true

            }
        }
    }


}