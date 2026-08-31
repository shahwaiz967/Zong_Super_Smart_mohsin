package com.appyeditors.smartbundle.ui.fourg.Activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.AdManager.displayBannerAd
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
//import com.appyeditors.smartbundle.ads.AdManager.displayBannerAd
import com.appyeditors.smartbundle.databinding.ActivitySpeedTestBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable
import com.appyeditors.smartbundle.ui.fourg.utils.newScreen

class SpeedTestActivity : BaseActivity() {
    lateinit var binding: ActivitySpeedTestBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySpeedTestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (GlobalVariables.bannerAdType.isAdAvailable)
            displayBannerAd(
                context = this,
                adLayout = binding.adNative,
                parentLayout = binding.nativeAd,
                loadingText = binding.adNativeText,
                adType = if (GlobalVariables.bannerAdType == 1) 2 else 5,
                bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
            )


        actionBar?.hide()
        goSeedTest()
    }

    private fun goSeedTest() {
        binding.textView.setOnClickListener {
            RewardedAdManager.show(
                activity = this,
                adUnitId = GlobalVariables.rewardedId,
                remoteFlag = GlobalVariables.rewardedIn4G,
                onRewarded = {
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
                },
                onSkipped = {
                    AlertDialog.Builder(this)
                        .setTitle("Unlock Failed")
                        .setMessage("You must watch the full ad to unlock this premium content.")
                        .setPositiveButton("OK", null)
                        .show()
                }
            )

        }
    }

    fun BackBtnClick(view: View) {
        finish()
    }
}