package com.appyeditors.smartbundle.ui.intro

import android.content.Intent
import android.os.Bundle
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import com.appyeditors.smartbundle.ui.BaseActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.adapter.IntroInfoOneAdapter
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.ActivityIntroInfoOneBinding
import com.appyeditors.smartbundle.model.IntroItem

class IntroInfoOneActivity : BaseActivity() {
    private lateinit var binding: ActivityIntroInfoOneBinding
    private lateinit var adapter: IntroInfoOneAdapter
    private var selectedPackageType: String = "Daily Packages"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityIntroInfoOneBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        AdManager.displayAd(
            context = this,
            adLayout = findViewById(R.id.adNative),
            parentLayout = findViewById(R.id.ad_container),
            loadingText = findViewById(R.id.adNativeText),
            adItem = GlobalVariables.adsConfig.introOneBanner
        )

        val introItemList = listOf(
            IntroItem("Daily Packages", "1-Day validity internet, call & SMS bundles"),
            IntroItem("Weekly Packages", "7-Day best value hybrid & data offers"),
            IntroItem("Monthly Packages", "30-Day super savings & high data bundles"),
            IntroItem("Bi-Monthly Packages", "60-Day extended validity bundle offers"),
            IntroItem("Yearly Packages", "365-Day annual package deals"),
            IntroItem("Super Card", "All-in-one hybrid super card offers"),
            IntroItem("Super Card Max", "Maximum data, call minutes & SMS super card")
        )

        selectedPackageType = introItemList[0].title

        adapter = IntroInfoOneAdapter(introItemList) { selectedItem, _ ->
            selectedPackageType = selectedItem.title
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.nextButton.setOnClickListener {
            val prefs = getSharedPreferences("app_pref", MODE_PRIVATE)
            prefs.edit().putString("selected_package_pref", selectedPackageType).apply()

            val intent = Intent(this, IntroInfoTwoActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}