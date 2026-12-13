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
import com.appyeditors.smartbundle.model.AdItem
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.model.PkgItem

class DeviceActivity : BaseActivity() {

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
            adItem = GlobalVariables.adsConfig.deviceOffersBanner
        )

        binding.back.setOnClickListener { finish() }
        binding.title.text = "Device Offers"

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@DeviceActivity)
            setHasFixedSize(true)
        }

        // Add package data
        productList.apply {
            add(Package1(1, "Helpline", "111", "", ""))
            add(AdItem)
            add(Package1(27, "Check Minutes", "*110#", "", ""))
            add(Package1(9, "Check SMS", "*110#", "", ""))
            add(Package1(10, "Check MBs", "*114*1*2#", "", ""))
            add(Package1(8, "My Offer/Package Info", "*444#", "", ""))
            add(Package1(2, "Check Sim Number", "*99#", "", ""))
            add(Package1(3, "Card Recharge", "*123*14 Digits Card Number#", "", ""))
            add(Package1(4, "Balance Check", "*111#", "", ""))
            add(Package1(5, "Advance Balance", "*112#", "", ""))
            add(Package1(28, "Unsubscribe Advance Balance", "*112*4#", "", ""))
            add(Package1(26, "Super Card Info", "*610#", "", ""))
            add(Package1(12, "Balance Share", "*100*Mobile Number*Amount#", "", ""))
            add(
                Package1(
                    11,
                    "Sim Lagao Offer",
                    "*551#",
                    "Equal number of resources will be allocated on daily basis for 60 days. 50 Jazz Minutes Daily but these minutes are not valid between 6PM - 10PM. 1500 MBs for 2G only will be given upon subscription and it will remain valid for 60 Days",
                    "Note"
                )
            )
            add(
                Package1(
                    29,
                    "Check MBs, Call, SMS of Sim Lagao Offer",
                    "*553*2#",
                    "Check Remainngs Call, MBs and SMS",
                    "Note"
                )
            )
            add(Package1(30, "New Sim Offer", "*191#", "", "Note"))
            add(Package1(25, "OwnerShip Confirmation", "*668#", "", ""))
            add(
                Package1(
                    13,
                    "SMS Blocking",
                    "*420#",
                    "Block unwanted calls and messages with Jazz Call & SMS Blocker to get rid of unwanted callers. It has service charges of 0.99 including tax per day. Total of 50 numbers can be added in the Black List and 50 in the whitelist.",
                    "Note"
                )
            )
            add(
                Package1(
                    14,
                    "Check OwnerShip of Number",
                    "Type 'Name' and send SMS to 300 ",
                    "",
                    ""
                )
            )
            add(Package1(15, "Details about Data Bundles (Prepaid)", "*443#", "", ""))
            add(Package1(16, "Details about Data Bundles (Postpaid)", "*446#", "", ""))
            add(
                Package1(
                    17,
                    "Check Active Services on Number",
                    "Type 'List' and send SMS to 6611",
                    "",
                    ""
                )
            )
            add(Package1(18, "Call waiting", "*43#", "", ""))
            add(
                Package1(
                    19,
                    "Deactivate Mobitunes",
                    "Type 'Unsub' and send SMS to 230",
                    "",
                    ""
                )
            )
            add(
                Package1(
                    20,
                    "Mobilink Chat",
                    "Type 'Chat' and send SMS to 636",
                    "",
                    ""
                )
            )
            add(Package1(21, "Zero Balance Call", "*600#", "", ""))
            add(
                Package1(
                    22,
                    "Sim Unlock PUK Code",
                    "Default PUK Code is 99999999",
                    "If you have not set any PIN code on your device then Jazz default PUK code is 99999999. This method works on active Sims.",
                    "Note"
                )
            )
            add(
                Package1(
                    23,
                    "Sim Unlock PUK2 Code",
                    "Default PUK2 Code is 56789123",
                    "If you have not set any PIN code on your device then Jazz default PUK2 code is 56789123. This method works on active Sims.",
                    "Note"
                )
            )
            add(
                Package1(
                    24,
                    "Sim Unlock PIN2 Code",
                    "Default PIN Code is 1234",
                    "If you have not set any PIN code on your device then Jazz default PIN2 code is 1234. This method works on active Sims.",
                    "Note"
                )
            )
        }

        adapter = PacakagesOtherAdapter(this, productList)
        binding.recyclerView.adapter = adapter

        // Interstitial on dial button press
        adapter.setOnDialClickListener { ussdCode ->
            val dialInter = GlobalVariables.adsConfig.deviceOffersDialInter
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
