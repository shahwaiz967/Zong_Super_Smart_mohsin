package com.appyeditors.smartbundle.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import com.appyeditors.smartbundle.ui.fourg.utils.edgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.edit
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.ads.managers.RewardedAdManager
import com.google.android.material.navigation.NavigationView
import com.appyeditors.smartbundle.databinding.ActivityHomeBinding
import com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding.OnBoardingScreenActivity
import com.appyeditors.smartbundle.ui.fourg.Activities.MainActivity
import com.appyeditors.smartbundle.ui.fourg.Activities.NetSpeedActivity
import com.appyeditors.smartbundle.ui.fourg.Activities.SpeedTestActivity
import com.appyeditors.smartbundle.ui.fourg.utils.newScreen
import com.appyeditors.smartbundle.ui.packages.CityActivity
import com.appyeditors.smartbundle.ui.packages.DeviceActivity
import com.appyeditors.smartbundle.ui.packages.ImportantSimCodeActivity
import com.appyeditors.smartbundle.ui.packages.allinone.AllInOneActivity
import com.appyeditors.smartbundle.ui.packages.international.InternationalOffers
import com.appyeditors.smartbundle.ui.packages.internet.InternetActivity
import com.appyeditors.smartbundle.ui.packages.other.AdvanceBalanceActivity
import com.appyeditors.smartbundle.ui.packages.other.BalanceCheckActivity
import com.appyeditors.smartbundle.ui.packages.other.CheckMbActivity
import com.appyeditors.smartbundle.ui.packages.sms.SmsActivity

class HomeActivity : BaseActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var prefs: SharedPreferences

    private val PREFS_NAME = "click_prefs"
    private val CLICK_COUNT_KEY = "click_count"
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.mainContent) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Preload standard interstitial
        InterstitialManager.preload(applicationContext, GlobalVariables.interstitialId)

        // Banner ad at bottom
        AdManager.displayBannerAd(
            context = this, adLayout = findViewById(R.id.adBanner),
            parentLayout = findViewById(R.id.ad_container),
            loadingText = findViewById(R.id.adNativeText), adType = 3,
            bannerId = GlobalVariables.collapsibleBannerId,
            nativeId = ""
        )
        AdManager.displayBannerAd(
            context = this, adLayout = findViewById(R.id.adBannerCenter),
            parentLayout = findViewById(R.id.ad_containerCenter),
            loadingText = findViewById(R.id.adNativeTextCenter), adType = 4,
            bannerId = "",
            nativeId = GlobalVariables.nativeId
        )

        // ---- SharedPrefs ----
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        clickCount = prefs.getInt(CLICK_COUNT_KEY, 0)

        binding.openDrawer.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        binding.navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_language -> {
                    startActivity(Intent(this, LanguageActivity::class.java))
                }

                R.id.nav_dark_mode -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                }

                R.id.nav_remove_ad -> {
                    Toast.makeText(this, getString(R.string.ad_free_coming_soon), Toast.LENGTH_SHORT).show()
                }

                R.id.nav_how_to_use -> {
                    startActivity(
                        Intent(
                            this,
                            com.appyeditors.smartbundle.ui.devicecodes.ui.tip.TipsActivity::class.java
                        )
                    )
                }

                R.id.nav_privacy -> {
                    startActivity(Intent(this, PrivacyPolicyPageActivity::class.java))
                }

                R.id.nav_share -> {
                    shareApp()
                }

                R.id.nav_rate -> {
                    rateUs()
                }
            }
            binding.drawerLayout.closeDrawers()
            true
        }

        // Category Button Container Clicks
        binding.btnCategoryCall.setOnClickListener { handleClick(AllInOneActivity::class.java) }
        binding.btnCategorySms.setOnClickListener { handleClick(SmsActivity::class.java) }
        binding.btnCategoryInternet.setOnClickListener { handleClick(InternetActivity::class.java) }
        binding.btnCategoryCity.setOnClickListener { handleClick(CityActivity::class.java) }
        binding.btnCategoryHybrid.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    InternationalOffers::class.java
                )
            )
        }
        binding.btnCategoryDevice.setOnClickListener { handleClick(DeviceActivity::class.java) }

        // Banners & Promo Cards
        binding.btnInternetSpeedTest.setOnClickListener { handleClick(com.appyeditors.smartbundle.ui.fourg.Activities.NetSpeedActivity::class.java) }
        binding.imgSpeedTest.setOnClickListener { handleClick(com.appyeditors.smartbundle.ui.fourg.Activities.NetSpeedActivity::class.java) }
        binding.importantsimcodeBanner.setOnClickListener { handleClick(ImportantSimCodeActivity::class.java) }
        binding.cardFourG.setOnClickListener { handleClick(MainActivity::class.java) }
        binding.cardDeviceCodes.setOnClickListener { handleClick(OnBoardingScreenActivity::class.java) }

        // Bottom Utility Icon Clicks
        binding.emergencyBtn.setOnClickListener { handleClick(BalanceCheckActivity::class.java) }
        binding.emergencyImg.setOnClickListener { handleClick(BalanceCheckActivity::class.java) }
        binding.zongSaveBtn.setOnClickListener { handleClick(AdvanceBalanceActivity::class.java) }
        binding.zongSaveImg.setOnClickListener { handleClick(AdvanceBalanceActivity::class.java) }
        binding.freeMbBtn.setOnClickListener { handleClick(CheckMbActivity::class.java) }
        binding.freeMbImg.setOnClickListener { handleClick(CheckMbActivity::class.java) }

        // Image View Clicks (inner icons)
        binding.allInOneImg.setOnClickListener { handleClick(AllInOneActivity::class.java) }
        binding.fourg.setOnClickListener { handleClick(MainActivity::class.java) }
        binding.deviceCodesImg.setOnClickListener { handleClick(OnBoardingScreenActivity::class.java) }
        binding.smsofferImg.setOnClickListener { handleClick(SmsActivity::class.java) }
        binding.internetofferImg.setOnClickListener { handleClick(InternetActivity::class.java) }
        binding.cityofferImg.setOnClickListener { handleClick(CityActivity::class.java) }
        binding.deviceofferImg.setOnClickListener { handleClick(DeviceActivity::class.java) }
        binding.importantsimcodeImg.setOnClickListener { handleClick(ImportantSimCodeActivity::class.java) }
        binding.mbCheckImg.setOnClickListener { handleClick(CheckMbActivity::class.java) }
        binding.advanceCheckImg.setOnClickListener { handleClick(AdvanceBalanceActivity::class.java) }
        binding.balancedCheckImg.setOnClickListener { handleClick(BalanceCheckActivity::class.java) }
        binding.globalofer.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    InternationalOffers::class.java
                )
            )
        }
        binding.mbCheckBtn.setOnClickListener { handleClick(CheckMbActivity::class.java) }
        binding.advanceCheckBtn.setOnClickListener { handleClick(AdvanceBalanceActivity::class.java) }
        binding.balancedCheckBtn.setOnClickListener { handleClick(BalanceCheckActivity::class.java) }
    }

    // ================================================================
    // ✔ SINGLE CLICK HANDLER FOR ALL AD BUTTONS (WITH CENTRALIZED ADS)
    // ================================================================
    private fun handleClick(target: Class<*>) {
        if (target == NetSpeedActivity::class.java) {
            RewardedAdManager.show(
                activity = this,
                adUnitId = GlobalVariables.rewardedId,
                remoteFlag = GlobalVariables.rewardedIn4G,
                onRewarded = {
                    startActivity(intent)
                },
                onSkipped = {
                    AlertDialog.Builder(this)
                        .setTitle(getString(R.string.unlock_failed))
                        .setMessage(getString(R.string.unlock_failed_message))
                        .setPositiveButton(getString(R.string.ok), null)
                        .show()
                }
            )

        } else {
            clickCount++
            prefs.edit { putInt(CLICK_COUNT_KEY, clickCount) }

            val intent = Intent(this@HomeActivity, target)

            if (clickCount % 2 == 0) {
                InterstitialManager.show(
                    activity = this,
                    adUnitId = GlobalVariables.interstitialId,
                    remoteFlag = 1 // enabled
                ) {
                    startActivity(intent)
                }
            } else {
                startActivity(intent)
            }
        }

    }

    @SuppressLint("GestureBackNavigation")
    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
            exitApp()
        }
    }

    private fun exitApp() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            val dialogView = layoutInflater.inflate(R.layout.dialog_exit, null)
            val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(true)
                .create()

            dialogView.findViewById<android.view.View>(R.id.btnCancel)?.setOnClickListener {
                dialog.dismiss()
            }
            dialogView.findViewById<android.view.View>(R.id.btnExit)?.setOnClickListener {
                dialog.dismiss()
                finishAffinity()
            }
            dialog.show()
        }
    }

    private fun moreApp() {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.setData(Uri.parse("https://play.google.com/store/apps/developer?id=Appy+Creators&hl=en"))
        startActivity(intent)
    }

    private fun rateUs() {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse("https://play.google.com/store/apps/details?id=${packageName}")
        startActivity(intent)
    }

    private fun sendFeedback() {
        val _Intent = Intent(Intent.ACTION_SEND)
        _Intent.setType("text/html")
        _Intent.putExtra(
            Intent.EXTRA_EMAIL,
            arrayOf<String?>(getString(R.string.mail_feedback_email))
        )
        _Intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.mail_feedback_subject))
        _Intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.mail_feedback_message))
        startActivity(Intent.createChooser(_Intent, getString(R.string.title_send_feedback)))
        Toast.makeText(this@HomeActivity, getString(R.string.feedback_email_toast), Toast.LENGTH_SHORT).show()
    }

    private fun shareApp() {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_subject))
            putExtra(
                Intent.EXTRA_TEXT,
                getString(R.string.share_text, packageName)
            )
        }
        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_via)))
    }
}
