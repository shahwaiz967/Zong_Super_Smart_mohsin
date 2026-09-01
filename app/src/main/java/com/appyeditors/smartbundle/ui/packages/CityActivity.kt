package com.appyeditors.smartbundle.ui.packages

import android.os.Bundle
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesAllAdapter
import com.appyeditors.smartbundle.fbAds.FbAdmanager
import com.appyeditors.smartbundle.model.Package
import com.facebook.ads.NativeAdLayout
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivityOtherBinding

class CityActivity : BaseActivity() {
    private lateinit var binding: ActivityOtherBinding
    private lateinit var adapter: PacakagesAllAdapter
    private val productList = ArrayList<Package>()
//    var fbAdmanager: FbAdmanager? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityOtherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        AdManager.displayBannerAd(
            context = this,
            adLayout = findViewById(R.id.adNative),
            parentLayout = findViewById(R.id.nativeAd),
            loadingText = findViewById(R.id.adNativeText),
            adType = 3,
            bannerId = GlobalVariables.collapsibleBannerId,
            nativeId = ""
        )

//        fbAdmanager = FbAdmanager(this)
//        val adContainer = findViewById<NativeAdLayout>(R.id.adLayout)
//
//        // Clear previous ad
//        adContainer.removeAllViews()
//        fbAdmanager!!.loadFbNativeBanner(
//            this@CityActivity,
//            getString(R.string.facebook_native_banner_id),
//            findViewById(R.id.adLayout)
//        )


        binding.back.setOnClickListener {
            finish()
        }

        binding.title.text = "City Offers"

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@CityActivity)
            setHasFixedSize(true)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        // Add city-specific packages
        productList.add(
            Package(
                1,
                "Apna Shehar Mandibahauddin Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "140",
                "*4466#",
                "-",
                "-",
                "Eligibility: Apna Shehr Mandibahauddin Offer is expanded to entire city"
            )
        )
        productList.add(
            Package(
                1879,
                "Apna Shehar Mandibahauddin Plus Offer",
                "2000",
                "80",
                "2000",
                "8 GB",
                "7 Day",
                "200",
                "*4466#",
                "-",
                "-",
                "Eligibility: Apna Shehr Mandibahauddin Offer is expanded to entire city"
            )
        )
        productList.add(
            Package(
                2,
                "Apna Shehar Punjab Offer",
                "5000",
                "120",
                "5000",
                "8 GB",
                "7 Day",
                "250",
                "*2222#",
                "-",
                "-",
                "Eligibility: Apna Shehr Punjab Offer is expanded to entire central Region"
            )
        )
        productList.add(
            Package(
                3,
                "Apna Shehar Chiniot Offer",
                "1000",
                "30",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*5522#",
                "-",
                "-",
                "Eligibility: Apna Shehr Chiniot Offer is expanded to entire central Region"
            )
        )
        productList.add(
            Package(
                4,
                "Apna Shehar Jhang Offer",
                "300",
                "25",
                "300",
                "5 GB",
                "7 Day",
                "160",
                "*4499#",
                "-",
                "-",
                "Eligibility: Apna Shehr Jhang Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                433,
                "Apna Shehar Jhang Plus Offer",
                "2000",
                "60",
                "2000",
                "8 GB",
                "7 Day",
                "200",
                "My Zong App",
                "-",
                "-",
                "4 GB Only For WhatsApp Eligibility: Apna Shehr Gilgit Baltistan Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                4303,
                "Apna Shehar Gilgit Baltistan Offer",
                "1000",
                "40",
                "1000",
                "4 GB",
                "7 Day",
                "110",
                "*4466#",
                "-",
                "-",
                "Eligibility: Apna Shehr Jhang Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                7,
                "Apna Shehar Hafizabad Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*4488#",
                "-",
                "-",
                "Eligibility: Apna Shehr Hafizabad Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                8,
                "Apna Shehar Kasur Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "140",
                "*4477#",
                "-",
                "-",
                "Eligibility: Apna Shehr Kasur Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                9,
                "Apna Shehar Shorkot Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "140",
                "*7722#",
                "-",
                "-",
                "Eligibility: Apna Shehr Shorkot Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                10,
                "Apna Shehar Gojra Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*4466#",
                "-",
                "-",
                "Eligibility: Apna Shehr Gojra Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                10,
                "Apna Shehar Gojra Plus Offer",
                "2000",
                "60",
                "2000",
                "8 GB",
                "7 Day",
                "200",
                "*4466#",
                "-",
                "-",
                "Eligibility: Apna Shehr Gojra Plus Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                11,
                "Apna Shehar Muzafargarh Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "130",
                "*7744#",
                "-",
                "-",
                "Eligibility: Apna Shehr Muzafargarh Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                12,
                "Apna Shehar Narowal Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*7711#",
                "-",
                "-",
                "Eligibility: Apna Shehr Narowal Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                13,
                "Apna Shehar Shakargarh Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6299#",
                "-",
                "-",
                "Eligibility: Apna Shehr Shakargarh Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                14,
                "Apna Shehar Faisalabad Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*9988#",
                "-",
                "-",
                "Eligibility: Apna Shehr Faisalabad Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                15,
                "Apna Shehar Ranipur Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "160",
                "*5959#",
                "-",
                "-",
                "Eligibility: Apna Shehr Ranipur Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                16,
                "Apna Shehar Mehrabpur Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "170",
                "*4747#",
                "-",
                "-",
                "Eligibility: Apna Shehr Mehrabpur Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                17,
                "Apna Shehar Moro Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "160",
                "*5757#",
                "-",
                "-",
                "Eligibility: Apna Shehr Moro Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                18,
                "Apna Shehar Khairpur Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*4646#",
                "-",
                "-",
                "Eligibility: Apna Shehr Khairpur Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                19,
                "Apna Shehar Lodhran Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*6233#",
                "-",
                "-",
                "Eligibility: Apna Shehr Lodhran Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                20,
                "Apna Shehar Pakpattan Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*6255#",
                "-",
                "-",
                "Eligibility: Apna Shehr Pakpattan Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                21,
                "Apna Shehar DI Khan Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*8800#",
                "-",
                "-",
                "Eligibility: Apna Shehr DI Khan Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                22,
                "Apna Shehar Tank Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*8811#",
                "-",
                "-",
                "Eligibility: Apna Shehr Tank Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                23,
                "Apna Shehar Renala Khurd Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6288#",
                "-",
                "-",
                "Eligibility: Apna Shehr Renala Khurd Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                24,
                "Apna Shehar Khushab Offer",
                "300",
                "25",
                "300",
                "5 GB",
                "7 Day",
                "140",
                "*7766#",
                "-",
                "-",
                "Eligibility: Apna Shehr Khushab Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                25,
                "Apna Shehar Kot Addu Offer",
                "1000",
                "30",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6111#",
                "-",
                "-",
                "Eligibility: Apna Shehr Kot Addu Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                26,
                "Apna Shehar Mianwali Offer",
                "300",
                "25",
                "300",
                "5 GB",
                "7 Day",
                "140",
                "*7755#",
                "-",
                "-",
                "Eligibility: Apna Shehr Mianwali Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                27,
                "Apna Shehar Kamoki Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*7700#",
                "-",
                "-",
                "Eligibility: Apna Shehr Kamoki Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                28,
                "Apna Shehar Layyah Offer",
                "1000",
                "30",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6222#",
                "-",
                "-",
                "Eligibility: Apna Shehr Layyah Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                29,
                "Apna Shehar Pattoki Offer",
                "1000",
                "0",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6266#",
                "-",
                "-",
                "Eligibility: Apna Shehr Pattoki Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                30,
                "Apna Shehar Bhai Pheru Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*6277#",
                "-",
                "-",
                "Eligibility: Apna Shehr Bhai Pheru Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                31,
                "Apna Shehar Pano Aqil Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*6255#",
                "-",
                "-",
                "Eligibility: Apna Shehr Pano Aqil Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                32,
                "Apna Shehar Ghotki Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*4422#",
                "-",
                "-",
                "Eligibility: Apna Shehr Ghotki Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                33,
                "Apna Shehar Daharki Offer",
                "300",
                "40",
                "300",
                "5 GB",
                "7 Day",
                "150",
                "*4433#",
                "-",
                "-",
                "Eligibility: Apna Shehr Dharki Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                34,
                "Apna Shehar Sarai Alamghir Offer",
                "1000",
                "30",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*5599#",
                "-",
                "-",
                "Eligibility: Apna Shehr Sarai Aalamghir Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                35,
                "Apna Shehar Dina Offer",
                "1000",
                "30",
                "1000",
                "5 GB",
                "7 Day",
                "170",
                "*5588#",
                "-",
                "-",
                "Eligibility: Apna Shehr Dina Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                36,
                "Apna Shehar Jhelum Offer",
                "1000",
                "30",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*5577#",
                "-",
                "-",
                "Eligibility: Apna Shehr Jhelum Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                37,
                "Apna Shehar Kallar Kahar Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "160",
                "*5544#",
                "-",
                "-",
                "Eligibility: Apna Shehr Kallar Kahar Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                38,
                "Apna Shehar Talagang Offer",
                "1000",
                "40",
                "1000",
                "5 GB",
                "7 Day",
                "150",
                "*5533#",
                "-",
                "-",
                "Eligibility: Apna Shehr Talagang Offer is expanded to entire central City"
            )
        )
        productList.add(
            Package(
                41,
                "Weekly Punjab Bachat Offer",
                "500",
                "30",
                "0",
                "2 GB",
                "7 Day",
                "99 Inc. Tax",
                "*4444#",
                "-",
                "-",
                "Eligibility Criteria: Punjab based user"
            )
        )
        productList.add(
            Package(
                4331,
                "Haftawar Punjab Offer",
                "1000",
                "100",
                "1000",
                "3 GB",
                "7 Day",
                "180",
                "*476#",
                "-",
                "-",
                "Eligibility Criteria: Punjab based user"
            )
        )
        productList.add(
            Package(
                4441,
                "Monthly Supreme Punjab Offer",
                "5000",
                "400",
                "5000",
                "22 GB",
                "30 Day",
                "1000",
                "*4545#",
                "-",
                "-",
                "10 GB + (12 GB For Youtube) Eligibility Criteria: Punjab based user"
            )
        )
        productList.add(
            Package(
                4551,
                "Mahana Punjab Offer",
                "3000",
                "400",
                "3000",
                "4 GB",
                "30 Day",
                "590",
                "*676#",
                "-",
                "-",
                "3 GB + (1 GB For Youtube) Eligibility Criteria: Punjab based user"
            )
        )
        productList.add(
            Package(
                43,
                "Daily Mehran Offer",
                "Unlimited",
                "0",
                "500",
                "100 MB",
                "1 Day",
                "30",
                "*2345#",
                "-",
                "-",
                "Dial *2345# and choose the offer of your choice. Valid (Till 12:00 night)"
            )
        )
        productList.add(
            Package(
                44,
                "Weekly Mehran Offer",
                "Unlimited",
                "0",
                "7000",
                "1 GB",
                "7 Day",
                "180",
                "*2345#",
                "-",
                "-",
                "1000 Sms/day. Dial *2345# and choose the offer of your choice. These offers are available in entire Sindh province except Karachi"
            )
        )
        productList.add(
            Package(
                45,
                "Monthly Mehran Offer",
                "Unlimited",
                "0",
                "30000",
                "2 GB",
                "30 Day",
                "540",
                "*2345#",
                "-",
                "-",
                "1000 Sms/day. Dial *2345# and choose the offer of your choice. These offers are available in entire Sindh province except Karachi"
            )
        )
        productList.add(
            Package(
                46,
                "Karachi Offer",
                "5000",
                "100",
                "5000",
                "10 GB",
                "7 Day",
                "280",
                "*54#",
                "-",
                "-",
                "5 GB 1am-9am. Eligibility: Customers of Karachi city"
            )
        )
        productList.add(
            Package(
                47,
                "Sindh Offer",
                "5000",
                "100",
                "5000",
                "10 GB",
                "7 Day",
                "280",
                "*54#",
                "-",
                "-",
                "5 GB 1am-9am. Eligibility: Customers of Sindh city"
            )
        )
        productList.add(
            Package(
                48,
                "Karachi Daily Offer",
                "Unlimited",
                "0",
                "0",
                "125 MB",
                "1 Day",
                "20",
                "*544#",
                "-",
                "-",
                "Valid till midnight same day"
            )
        )
        productList.add(
            Package(
                49,
                "Karachi Weekly Offer",
                "Unlimited",
                "0",
                "1000",
                "0",
                "7 Day",
                "76 Inc. Tax",
                "'KHI6' Send to 522",
                "-",
                "-",
                "1000 SMS For Whole Week"
            )
        )
        productList.add(
            Package(
                50,
                "Karachi Monthly Offer",
                "Unlimited",
                "0",
                "1000",
                "0",
                "30 Day",
                "238 Inc. Tax",
                "'KHI' Send to 522",
                "-",
                "-",
                "1000 SMS For Whole Month"
            )
        )

        adapter = PacakagesAllAdapter(this, productList)
        binding.recyclerView.adapter = adapter
    }

    override fun onBackPressed() {
        finish()
    }
}