package com.appyeditors.smartbundle.ui.packages.other

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.adapter.PacakagesOtherAdapter
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityOtherBinding
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.model.PkgItem
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable

class CheckMbActivity : BaseActivity() {
    private lateinit var binding: ActivityOtherBinding
    private lateinit var adapter: PacakagesOtherAdapter
    private var productList = ArrayList<PkgItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityOtherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Collapsible banner at bottom
        if (GlobalVariables.bannerAdType.isAdAvailable)
            AdManager.displayBannerAd(
                context = this,
                adLayout = binding.adNative,
                parentLayout = binding.nativeAd,
                loadingText = binding.adNativeText,
                adType = if (GlobalVariables.bannerAdType == 1) 3 else 5,
                bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
            )


        binding.title.text = "Check MBs"
        binding.back.setOnClickListener { finish() }

        productList = ArrayList()
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        productList.add(Package1(1, "Check MBs", "*102#", "", ""))

        adapter = PacakagesOtherAdapter(this, productList)
        binding.recyclerView.adapter = adapter

        // Interstitial on dial button press
        adapter.setOnDialClickListener { ussdCode ->
            if (GlobalVariables.interstitialOnDialButton == 1) {
                InterstitialManager.show(
                    activity = this,
                    adUnitId = GlobalVariables.interstitialId,
                    remoteFlag = GlobalVariables.interstitialOnDialButton
                ) {
                    dialCode(ussdCode)
                }
            } else {
                dialCode(ussdCode)
            }
        }
    }

    private fun dialCode(code: String) {
        try {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${Uri.encode(code)}")))
        } catch (e: Exception) { /* ignore */
        }
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        finish()
    }
}