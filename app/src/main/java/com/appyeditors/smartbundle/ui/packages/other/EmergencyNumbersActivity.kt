package com.appyeditors.smartbundle.ui.packages.other

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesOtherAdapter
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityOtherBinding
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.model.PkgItem
import com.appyeditors.smartbundle.ui.BaseActivity
import com.appyeditors.smartbundle.ui.fourg.utils.isAdAvailable

class EmergencyNumbersActivity : BaseActivity() {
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
        if (GlobalVariables.bannerAdType.isAdAvailable)
            AdManager.displayBannerAd(
                context = this,
                adLayout = binding.adNative,
                parentLayout = binding.nativeAd,
                loadingText = binding.adNativeText,
                adType =5,
                bannerId = GlobalVariables.collapsibleBannerId, nativeId = GlobalVariables.nativeId
            )


        binding.title.text = "Emergency Numbers"
        binding.back.setOnClickListener { finish() }

        productList = ArrayList()
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        productList.add(Package1(1, "🚓 Police", "15", "", ""))
        productList.add(Package1(2, "🚑 Rescue 1122", "1122", "", ""))
        productList.add(Package1(3, "🚒 Fire Brigade", "16", "", ""))
        productList.add(Package1(4, "🚑 Edhi Ambulance", "115", "", ""))
        productList.add(Package1(5, "🚑 Chhipa Ambulance", "1020", "", ""))
        productList.add(Package1(6, "🛣️ Motorway Police", "130", "", ""))
        productList.add(Package1(7, "⚡ WAPDA/ بجلی شکایت", "118", "", ""))
        productList.add(Package1(8, "📞 PTCL Complaint", "1218", "", ""))
        productList.add(Package1(9, "🆘 Disaster Management / NDMA", "1700", "", ""))
        productList.add(Package1(10, "👩 Women Helpline", "1099", "", ""))
        productList.add(Package1(11, "⚖️ Human Rights Helpline", "1099", "", ""))
        productList.add(Package1(12, "👶 Child Protection", "1121", "", ""))
        productList.add(Package1(13, "🛡️ FIA Helpline", "1991", "", ""))
        productList.add(Package1(14, "💻 Cyber Crime", "1991", "", ""))
        productList.add(Package1(15, "🛂 Passport Helpline", "051-111-344-777", "", ""))
        productList.add(Package1(16, "🚔 Anti-Narcotics Force", "1415", "", ""))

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