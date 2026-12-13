package com.appyeditors.smartbundle.ui.fourg.Activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Toast
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.ads.AdManager.displayAd
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivityLteModeBinding
import com.appyeditors.smartbundle.ui.SettingsActivity
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.NetSpeed
import dev.jahidhasanco.networkusage.Interval
import dev.jahidhasanco.networkusage.NetworkType
import dev.jahidhasanco.networkusage.NetworkUsageManager
import dev.jahidhasanco.networkusage.Util

class LteModeActivity : BaseActivity() {

    lateinit var binding: ActivityLteModeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityLteModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainSee) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        toolbar()

        displayAd(
            context = this,
            adLayout = binding.adNative,
            parentLayout = binding.nativeAd,
            loadingText = binding.adNativeText,
            adItem = GlobalVariables.adsConfig.lteModeNative
        )

        val networkUsage = NetworkUsageManager(this, Util.getSubscriberId(this))
        val handler = Handler(Looper.getMainLooper())
        val runnableCode = object : Runnable {
            override fun run() {
                val now = networkUsage.getUsageNow(NetworkType.ALL)
                val speeds = NetSpeed.calculateSpeed(now.timeTaken, now.downloads, now.uploads)

                binding.apply {
                    incomingTv.text = "${speeds[1].speed + speeds[1].unit}"
                    outgoingTv.text = "${speeds[2].speed + speeds[2].unit}"
                }
                handler.postDelayed(this, 1000)
            }
        }
        runnableCode.run()
    }

    private fun toolbar() {
        binding.btn4GLteOnly.setOnClickListener {
            openRadioInfo()
        }

        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        binding.btnSpeedTest.setOnClickListener {
            startActivity(Intent(this, NetSpeedActivity::class.java))
        }

        binding.btnDataUsage.setOnClickListener {
            startActivity(Intent(this, DataUsageActivity::class.java))
        }

        binding.btnSignalStrength.setOnClickListener {
            startActivity(Intent(this, SignalStrengthActivity::class.java))
        }

        binding.btnSimInfo.setOnClickListener {
            startActivity(Intent(this, SimInfoActivity::class.java))
        }

        binding.btnHowToUseContainer.setOnClickListener {
            startActivity(Intent(this, BoardingActivity::class.java))
        }

        binding.below11Android.setOnClickListener {
            openRadioInfo()
        }

        binding.above11Android.setOnClickListener {
            openRadioInfo()
        }
    }

    private fun openRadioInfo() {
        try {
            val intent = Intent("android.intent.action.MAIN")
            intent.setClassName("com.android.settings", "com.android.settings.RadioInfo")
            startActivity(intent)
            return
        } catch (e: Exception) {
            try {
                val intent = Intent("android.intent.action.MAIN")
                intent.setClassName("com.android.phone", "com.android.phone.settings.RadioInfo")
                startActivity(intent)
                return
            } catch (e2: Exception) {
                Toast.makeText(
                    this,
                    "Sorry! It seems your device doesn't support direct radio info settings",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun BackBtnClick(view: View) {
        finish()
    }
}