package com.appyeditors.smartbundle.ui.fourg.Activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
import com.appyeditors.smartbundle.databinding.ActivityMainsBinding
import com.appyeditors.smartbundle.ui.SettingsActivity
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.newScreen

class MainActivity : BaseActivity() {

    lateinit var binding: ActivityMainsBinding

    @RequiresApi(Build.VERSION_CODES.S)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainSee) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Native/Collapsible ad inside 4G screen
        AdManager.displayBannerAd(
            this,
            binding.adNative,
            binding.nativeAd,
            binding.adNativeText,
            GlobalVariables.balanceBannerType, // collapsible banner bottom
            "", ""
        )

        // Pre-load rewarded ad
        RewardedAdManager.preload(applicationContext)

        buttonClicks()

        if (!isNotificationPermission()) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 11)
        }
    }

    private fun isNotificationPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    private fun buttonClicks() {
        binding.settingsIconeBtn.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        binding.lteModeBtn.setOnClickListener {
            promptUnlockFeature { newScreen(LteModeActivity::class.java) }
        }

        binding.dataUsageBtn.setOnClickListener {
            promptUnlockFeature { newScreen(DataUsageActivity::class.java) }
        }

        binding.speedTestBtn.setOnClickListener {
            promptUnlockFeature { newScreen(NetSpeedActivity::class.java) }
        }

        binding.simInfoBtn.setOnClickListener {
            promptUnlockFeature { newScreen(SimInfoActivity::class.java) }
        }

        binding.signalSrengthBtn.setOnClickListener {
            promptUnlockFeature { newScreen(SignalStrengthActivity::class.java) }
        }

        binding.btnHowToUseContainer.setOnClickListener {
            startActivity(Intent(this, BoardingActivity::class.java))
        }
    }

    /**
     * Shows a premium prompt requesting the user to watch a rewarded ad to unlock the 4G tools.
     * Respects Remote Config flag [GlobalVariables.rewardedIn4G].
     */
    private fun promptUnlockFeature(onUnlocked: () -> Unit) {
        if (GlobalVariables.rewardedIn4G == 0) {
            onUnlocked()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Unlock Premium 4G Tool")
            .setMessage("Watch a short video ad to unlock this premium 4G feature instantly!")
            .setCancelable(true)
            .setPositiveButton("Watch Ad") { dialog, _ ->
                dialog.dismiss()
                RewardedAdManager.show(
                    activity = this,
                    adUnitId = GlobalVariables.rewardedId,
                    remoteFlag = GlobalVariables.rewardedIn4G,
                    onRewarded = {
                        onUnlocked()
                    },
                    onSkipped = {
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Unlock Failed")
                            .setMessage("You must watch the full ad to unlock this premium content.")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    fun BackBtnClick(view: View) {
        InterstitialManager.show(
            activity = this,
            adUnitId = GlobalVariables.interstitialId,
            remoteFlag = 1
        ) {
            finish()
        }
    }
}
