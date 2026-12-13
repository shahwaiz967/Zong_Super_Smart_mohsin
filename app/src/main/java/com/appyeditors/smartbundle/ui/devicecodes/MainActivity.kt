package com.appyeditors.smartbundle.ui.devicecodes

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.appcompat.app.AlertDialog
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
import com.appyeditors.smartbundle.databinding.ActivityDevicecodeMainBinding
import com.appyeditors.smartbundle.ui.devicecodes.ui.brand.BrandActivity
import com.appyeditors.smartbundle.ui.devicecodes.ui.device.DeviceInfoActivity
import com.appyeditors.smartbundle.ui.devicecodes.ui.tip.TipsActivity
import com.appyeditors.smartbundle.ui.devicecodes.ui.trick.TrickActivity
import timber.log.Timber.Forest.log

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityDevicecodeMainBinding
    private lateinit var prefs: SharedPreferences

    private val PREFS_NAME = "click_prefs"
    private val CLICK_COUNT_KEY = "click_count"
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityDevicecodeMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Preload general ads
        val interConfig = GlobalVariables.adsConfig.deviceCodesInter
        val rewardedConfig = GlobalVariables.adsConfig.deviceCodesRewarded
        if (interConfig.isAdEnable) {
            InterstitialManager.preload(applicationContext, interConfig.adId)
        }
        if (rewardedConfig.isAdEnable) {
            RewardedAdManager.preload(applicationContext, rewardedConfig.adId)
        }

        // Native ad
        AdManager.displayAd(
            context = this,
            adLayout = binding.adNative,
            parentLayout = binding.adContainer,
            loadingText = binding.adNativeText,
            adItem = GlobalVariables.adsConfig.deviceCodesNative
        )

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        clickCount = prefs.getInt(CLICK_COUNT_KEY, 0)

        binding.btnMenu.setOnClickListener { finish() }

        // Highly prioritized rewarded ad trigger for Device / Secret codes
        binding.btnDeviceCode.setOnClickListener {
            promptUnlockCodes { handleClick(BrandActivity::class.java) }
        }
        binding.btnSecretTips.setOnClickListener {
            promptUnlockCodes { handleClick(TipsActivity::class.java) }
        }
        binding.btnSecretTricks.setOnClickListener {
            promptUnlockCodes { handleClick(TrickActivity::class.java) }
        }
        binding.btnDeviceInfo.setOnClickListener {
            handleClick(DeviceInfoActivity::class.java)
        }
    }

    private fun promptUnlockCodes(onUnlocked: () -> Unit) {
        val rewardedConfig = GlobalVariables.adsConfig.deviceCodesRewarded
        Log.d("MainActivity", "promptUnlockCodes: called, isEnable=${rewardedConfig.isAdEnable}")
        if (!rewardedConfig.isAdEnable) {
            Log.d("MainActivity", "promptUnlockCodes: skipping rewarded ad as disabled")
            onUnlocked()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Unlock Secret Codes")
            .setMessage("Watch a short video ad to unlock secret codes, tips, and tricks!")
            .setCancelable(true)
            .setPositiveButton("Unlock Now") { dialog, _ ->
                dialog.dismiss()
                Log.d("MainActivity", "promptUnlockCodes: calling RewardedAdManager.show with ID=${rewardedConfig.adId}")
                RewardedAdManager.show(
                    activity = this,
                    adUnitId = rewardedConfig.adId,
                    remoteFlag = 1,
                    onRewarded = {
                        Log.d("MainActivity", "promptUnlockCodes: onRewarded callback triggered")
                        onUnlocked()
                    },
                    onSkipped = {
                        Log.d("MainActivity", "promptUnlockCodes: onSkipped callback triggered")
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Unlock Failed")
                            .setMessage("You must watch the full ad to unlock the secret codes.")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                )
            }
            .setNegativeButton("Cancel") { _, _ ->
                Log.d("MainActivity", "promptUnlockCodes: user clicked Cancel")
            }
            .show()
    }

    private fun handleClick(target: Class<*>) {
        clickCount++
        prefs.edit { putInt(CLICK_COUNT_KEY, clickCount) }

        val intent = Intent(this@MainActivity, target)

        // Show Ad on EVEN clicks, Open Activity on ODD
        val interConfig = GlobalVariables.adsConfig.deviceCodesInter
        if (clickCount % 2 == 0) {
            InterstitialManager.show(
                activity = this,
                adUnitId = interConfig.adId,
                remoteFlag = if (interConfig.isAdEnable) 1 else 0
            ) {
                startActivity(intent)
            }
        } else {
            startActivity(intent)
        }
    }
}