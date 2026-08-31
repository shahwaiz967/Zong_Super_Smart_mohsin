package com.appyeditors.smartbundle.ui.fourg.Activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager.displayBannerAd
//import com.appyeditors.smartbundle.ads.AdManager.displayBannerAd
import com.appyeditors.smartbundle.databinding.ActivitySpeedTestBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.newScreen

class SpeedTestActivity : BaseActivity() {
    lateinit var binding: ActivitySpeedTestBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySpeedTestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayBannerAd(
            this, findViewById<FrameLayout>(R.id.adNative),
            findViewById<ConstraintLayout>(R.id.nativeAd),
            findViewById<TextView>(R.id.adNativeText), 5, "", ""
        )

        actionBar?.hide()
        goSeedTest()
    }

    private fun goSeedTest() {
        binding.textView.setOnClickListener {
            binding.textView.visibility= View.GONE
            binding.textView2.visibility= View.VISIBLE
            binding.progressBar.visibility= View.VISIBLE
            Handler(Looper.getMainLooper()).postDelayed({
                // Make the TextView visible after 3 seconds
                 newScreen(NetSpeedActivity::class.java)
                 binding.textView.visibility= View.VISIBLE
                 binding.textView2.visibility= View.INVISIBLE
                 binding.progressBar.visibility= View.INVISIBLE
            }, 2000)
        }
    }

    fun BackBtnClick(view: View) {
        finish()
    }
}