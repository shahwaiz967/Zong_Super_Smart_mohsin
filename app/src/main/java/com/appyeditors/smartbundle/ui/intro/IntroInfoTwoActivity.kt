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
import com.appyeditors.smartbundle.databinding.ActivityIntroInfoTwoBinding
import com.appyeditors.smartbundle.model.IntroItem

class IntroInfoTwoActivity : BaseActivity() {
    private lateinit var binding: ActivityIntroInfoTwoBinding
    private lateinit var adapter: IntroInfoOneAdapter
    private var selectedUseCase: String = "Daily Package Improve"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityIntroInfoTwoBinding.inflate(layoutInflater)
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
            adItem = GlobalVariables.adsConfig.introTwoBanner
        )

        val introItemList = listOf(
            IntroItem("Daily Offers", "Daily package updates & usage suggestions"),
            IntroItem("Weekly Offers", "Weekly bundle optimization & recommendations"),
            IntroItem("Monthly Offers", "High-data monthly bundle recommendations"),
            IntroItem("Bi-Monthly Offers", "Bi-monthly extended package suggestions"),
            IntroItem("Yearly Offers", "Year-round package management & savings"),
            IntroItem("Social Bundles", "WhatsApp, Facebook, YouTube & TikTok offers"),
            IntroItem("Device & MBB", "4G Router, MBB & Dongle bundle options")
        )

        selectedUseCase = introItemList[0].title

        adapter = IntroInfoOneAdapter(introItemList) { selectedItem, _ ->
            selectedUseCase = selectedItem.title
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.nextButton.setOnClickListener {
            val prefs = getSharedPreferences("app_pref", MODE_PRIVATE)
            prefs.edit().putString("selected_usecase_pref", selectedUseCase).apply()

            val intent = Intent(this, GetStartedActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}