package com.appyeditors.smartbundle.ui.packages

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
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

class ImportantSimCodeActivity : BaseActivity() {

    private lateinit var binding: ActivityOtherBinding
    private lateinit var adapter: PacakagesOtherAdapter
    private val productList = ArrayList<PkgItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityOtherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Collapsible banner
        AdManager.displayAd(
            context = this,
            adLayout = binding.adNative,
            parentLayout = binding.nativeAd,
            loadingText = binding.adNativeText,
            adItem = GlobalVariables.adsConfig.importantSimCodesBanner
        )

        binding.back.setOnClickListener { finish() }
        binding.title.text = "Important Sim Codes"

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@ImportantSimCodeActivity)
            setHasFixedSize(true)
        }

        // Add your Package1 entries
        productList.add(Package1(1, "Helpline", "310", "", ""))
        productList.add(Package1(9, "Check MBs", "*102#", "", ""))
        productList.add(Package1(7, "Check Minutes", "Send P to 102", "", ""))
        productList.add(Package1(8, "Check SMS", "*102*3#", "", ""))
        productList.add(Package1(4, "Balance Check", "*222#", "", ""))
        productList.add(Package1(5, "Advance Balance", "*911#", "", "OR"))
        productList.add(Package1(2, "Check Sim Number", "*8#", "", ""))
        productList.add(Package1(3, "Card Recharge", "*101*14 Digits Card Number#", "", ""))
        productList.add(
            Package1(
                10,
                "Sim Lagao Offer",
                "*2244#",
                "To activate the offer, enter your Zong Sim in your mobile phone. Get the Rs head off. 50 and dial *2244 # for 60 minutes to enjoy FREE Zong 6000 minutes, 6000 SMS and 4G internet 4000 MB.",
                "Note"
            )
        )
        productList.add(
            Package1(
                11,
                "Balance Share",
                "*828#",
                "Enter Recipient Mobile Number Enter amount of balance you want to share. Reply with 1 to confirm balance transfer",
                "Note"
            )
        )
        productList.add(
            Package1(
                12,
                "De-Activate Zong Missed Call Alerts Send",
                "Type 'Unsub' and send SMS to 6226",
                "",
                ""
            )
        )
        productList.add(
            Package1(
                13,
                "Activate Zong Missed Call Alerts",
                "Type 'Sub' and send SMS to 6226",
                "",
                ""
            )
        )
        productList.add(
            Package1(
                14,
                "De-activate Zong Dial Tune",
                "Type 'Unsub' and send SMS to 230",
                "",
                ""
            )
        )
        productList.add(
            Package1(
                15,
                "Sim Unlock PUK Code ",
                "Type <PUK> <Zong Number whose PUK Code unlocked> and send SMS to 308 from another Zong number. ",
                "Example: PUK 031xxxxxxx and send this SMS to 308. You will receive a PUK code for that number.",
                "Note"
            )
        )

        adapter = PacakagesOtherAdapter(this, productList)
        binding.recyclerView.adapter = adapter

        // Interstitial on dial button press
        adapter.setOnDialClickListener { ussdCode ->
            val dialInter = GlobalVariables.adsConfig.importantSimCodesDialInter
            if (dialInter.isAdEnable) {
                InterstitialManager.show(
                    activity = this,
                    adUnitId = dialInter.adId,
                    remoteFlag = 1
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
