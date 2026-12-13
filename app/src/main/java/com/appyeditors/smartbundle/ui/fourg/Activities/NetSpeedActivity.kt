package com.appyeditors.smartbundle.ui.fourg.Activities

import android.Manifest
import android.location.Location
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager.displayAd
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
import com.appyeditors.smartbundle.databinding.ActivityNetSpeedBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.GetSpeedTestHostsHandler
import com.appyeditors.smartbundle.ui.fourg.utils.HttpDownloadTest
import com.appyeditors.smartbundle.ui.fourg.utils.HttpUploadTest
import com.appyeditors.smartbundle.ui.fourg.utils.newScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import pub.devrel.easypermissions.AppSettingsDialog
import pub.devrel.easypermissions.EasyPermissions
import java.text.DecimalFormat
import java.util.HashSet

class NetSpeedActivity : BaseActivity(), EasyPermissions.PermissionCallbacks {

    lateinit var binding: ActivityNetSpeedBinding
    var getSpeedTestHostsHandler: GetSpeedTestHostsHandler? = null
    lateinit var dec: DecimalFormat
    var tempBlackList: HashSet<String>? = null
    var downloadTest: HttpDownloadTest? = null
    var uploadTest: HttpUploadTest? = null
    private lateinit var handler: Handler
    lateinit var startButton: Button
    var perms = arrayOf(Manifest.permission.ACCESS_FINE_LOCATION)
    @Volatile var isStoped = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityNetSpeedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainSee) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        displayAd(
            context = this,
            adLayout = binding.adBanner,
            parentLayout = binding.bannerAd,
            loadingText = binding.adNativeText,
            adItem = GlobalVariables.adsConfig.netSpeedBanner
        )

        handler = Handler(Looper.getMainLooper())
        dec = DecimalFormat("#.##")

        binding.pointerSpeedometer.withTremble = false
        binding.pointerSpeedometer.maxSpeed = 100f

        testSpeed()
    }

    fun testSpeed() {
        tempBlackList = HashSet()
        startButton = findViewById(R.id.btn_start)

        startButton.setOnClickListener {
            if (startButton.text == getString(R.string.start) || startButton.text == getString(R.string.restart_test)) {
                val rewardedConfig = GlobalVariables.adsConfig.netSpeedRewarded
                RewardedAdManager.show(
                    activity = this,
                    adUnitId = rewardedConfig.adId,
                    remoteFlag = if (rewardedConfig.isAdEnable) 1 else 0,
                    onRewarded = {
                        startNow()
                    },
                    onSkipped = {
                        AlertDialog.Builder(this)
                            .setTitle("Unlock Failed")
                            .setMessage("You must watch the full ad to unlock this premium content.")
                            .setPositiveButton("OK", null)
                            .show()
                    }
                )
            } else {
                isStoped = true
                downloadTest?.interrupt()
                uploadTest?.interrupt()
                binding.pointerSpeedometer.speedTo(0f)
                startButton.isEnabled = true
                startButton.text = getString(R.string.start)
            }
        }
    }

    private fun startNow(){
        isStoped = false
        startButton.isEnabled = false
        startButton.text = getString(R.string.stop)
        binding.incomingTv.text = "0.00 Mbps"
        binding.outgoingTv.text = "0.00 Mbps"
        binding.pointerSpeedometer.speedTo(0f)

        getSpeedTestHostsHandler = GetSpeedTestHostsHandler()
        getSpeedTestHostsHandler?.start()

        Thread {
            var timeCount = 60 // 6 seconds wait for host resolution
            while (getSpeedTestHostsHandler != null && !getSpeedTestHostsHandler!!.isFinished) {
                timeCount--
                try {
                    Thread.sleep(100)
                } catch (e: InterruptedException) {
                    break
                }
            }

            if (isStoped) return@Thread

            var testAddr = "https://speed.cloudflare.com/"
            getSpeedTestHostsHandler?.let {
                if (it.mapKey.isNotEmpty()) {
                    testAddr = it.mapKey[0] ?: "https://speed.cloudflare.com/"
                }
            }

            // 1. Download Test
            downloadTest = HttpDownloadTest(testAddr)
            downloadTest?.start()

            while (downloadTest != null && !downloadTest!!.isFinished && !isStoped) {
                val rate = downloadTest!!.instantDownloadRate
                runOnUiThread {
                    binding.incomingTv.text = "${dec.format(rate)} Mbps"
                    binding.pointerSpeedometer.speedTo(rate.toFloat().coerceIn(0f, 100f))
                }
                try { Thread.sleep(100) } catch (e: InterruptedException) { break }
            }

            if (downloadTest != null && !isStoped) {
                val finalRate = downloadTest!!.finalDownloadRate
                runOnUiThread {
                    binding.incomingTv.text = "${dec.format(finalRate)} Mbps"
                }
            }

            if (isStoped) return@Thread

            // 2. Upload Test
            uploadTest = HttpUploadTest(testAddr)
            uploadTest?.start()

            while (uploadTest != null && !uploadTest!!.isFinished && !isStoped) {
                val rate = uploadTest!!.instantUploadRate
                runOnUiThread {
                    binding.outgoingTv.text = "${dec.format(rate)} Mbps"
                    binding.pointerSpeedometer.speedTo(rate.toFloat().coerceIn(0f, 100f))
                }
                try { Thread.sleep(100) } catch (e: InterruptedException) { break }
            }

            if (uploadTest != null && !isStoped) {
                val finalUploadRate = uploadTest!!.finalUploadRate
                runOnUiThread {
                    binding.outgoingTv.text = "${dec.format(finalUploadRate)} Mbps"
                }
            }

            // Finish Test
            runOnUiThread {
                binding.pointerSpeedometer.speedTo(0f)
                startButton.isEnabled = true
                startButton.text = getString(R.string.restart_test)
            }
        }.start()
    }
    override fun onDestroy() {
        super.onDestroy()
        isStoped = true
        downloadTest?.interrupt()
        uploadTest?.interrupt()
        handler.removeCallbacksAndMessages(null)
    }

    override fun onPermissionsGranted(requestCode: Int, perms: MutableList<String>) {
        startButton.performClick()
    }

    override fun onPermissionsDenied(requestCode: Int, perms: MutableList<String>) {
        if (EasyPermissions.somePermissionPermanentlyDenied(this, perms)) {
            AppSettingsDialog.Builder(this).build().show()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        EasyPermissions.onRequestPermissionsResult(requestCode, permissions, grantResults, this)
    }

    fun BackBtnClick(view: View) {
        finish()
    }
}