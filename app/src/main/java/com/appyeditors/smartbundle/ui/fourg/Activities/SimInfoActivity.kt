package com.appyeditors.smartbundle.ui.fourg.Activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.telephony.SubscriptionInfo
import android.telephony.SubscriptionManager
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.annotation.RequiresApi
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager.displayAd
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivitySimInfosBinding
import com.appyeditors.smartbundle.ui.fourg.BaseActivity

class SimInfoActivity : BaseActivity() {

    private val phoneStatePermissionCode = 101
    lateinit var binding: ActivitySimInfosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivitySimInfosBinding.inflate(layoutInflater)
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
            adItem = GlobalVariables.adsConfig.simInfoBanner
        )

        checkPermission()
    }

    private fun checkPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_PHONE_STATE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.READ_PHONE_STATE),
                phoneStatePermissionCode
            )
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
                getSimDetails()
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP_MR1)
    private fun getSimDetails() {
        try {
            val subscriptionManager =
                getSystemService(TELEPHONY_SUBSCRIPTION_SERVICE) as SubscriptionManager
// Check for permission
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_PHONE_STATE
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                val subscriptionInfoList: List<SubscriptionInfo> =
                    subscriptionManager.activeSubscriptionInfoList!!
                for ((index, subscriptionInfo) in subscriptionInfoList.withIndex()) {
                    val carrierName = subscriptionInfo.carrierName.toString()
                    val displayName = subscriptionInfo.displayName.toString()
                    val countryIso = subscriptionInfo.countryIso
                    val mnc = subscriptionInfo.mnc.toString()
                    // Determine SIM slot and set the details accordingly
                    when (index) {
                        0 -> { // SIM one
                            binding.carrierSimOne.setText(carrierName)
                            binding.countryCOdeSimOne.setText(countryIso)
                            binding.mncSimOneTv.setText(mnc)
                            binding.displayNameSimOne.setText(displayName)
                        }

                        1 -> { // SIM two
                            binding.carrierSimTwo.setText(carrierName)
                            binding.countryCOdeSimTwo.setText(countryIso)
                            binding.mncSimTwoTv.setText(mnc)
                            binding.displayNameSimTwo.setText(displayName)
                        }

                        else -> {
                            // Handle the possibility of more than two SIM slots if necessary
                        }
                    }
                }
            } else {
                println("Permission not granted")
            }
        } catch (e: Exception) {
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == phoneStatePermissionCode && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getSimDetails()
        }
    }

    fun BackBtnClick(view: View) {
        finish()
    }
}