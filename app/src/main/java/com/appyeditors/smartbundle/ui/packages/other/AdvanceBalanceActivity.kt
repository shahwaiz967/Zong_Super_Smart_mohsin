package com.appyeditors.smartbundle.ui.packages.other

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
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

class AdvanceBalanceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOtherBinding
    private lateinit var adapter: PacakagesOtherAdapter
    private var productList = ArrayList<Package1>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOtherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Collapsible banner at bottom
        AdManager.displayBannerAd(
            this,
            binding.adNative,
            binding.nativeAd,
            binding.adNativeText,
            GlobalVariables.balanceBannerType,
            "", ""
        )

        // Large media native ad in empty space
        if (GlobalVariables.nativeInBalanceCheck == 1) {
            binding.nativeAdParent.visibility = View.VISIBLE
            AdManager.displayBannerAd(
                this,
                binding.nativeAdContainer,
                binding.nativeAdParent,
                null,
                5,   // type 5 = media native
                "", GlobalVariables.nativeId
            )
        }

        binding.title.text = "Advanced Balance Check"
        binding.back.setOnClickListener { finish() }

        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        productList = ArrayList()

        productList.add(Package1(1, "Advance Balance", "*911#", "", ""))

        adapter = PacakagesOtherAdapter(this, productList)
        binding.recyclerView.adapter = adapter

        // Interstitial on dial button press
        adapter.setOnDialClickListener { ussdCode ->
            if (GlobalVariables.interstitialOnDialButton == 1) {
                InterstitialManager.show(
                    activity   = this,
                    adUnitId   = GlobalVariables.interstitialId,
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
        } catch (e: Exception) { /* ignore */ }
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        finish()
    }
}