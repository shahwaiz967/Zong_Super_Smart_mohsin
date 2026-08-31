package com.appyeditors.smartbundle.ui

import android.graphics.Bitmap
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.appyeditors.smartbundle.databinding.ActivityPrivacyPolicyBinding

class PrivacyPolicyPageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPrivacyPolicyBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate with ViewBinding
        binding = ActivityPrivacyPolicyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // WebView setup
        binding.webView.settings.javaScriptEnabled = true
        binding.webView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                super.onPageStarted(view, url, favicon)
                binding.progressBar.visibility = View.VISIBLE   // ✅ Show ProgressBar
                binding.webView.visibility = View.INVISIBLE     // ✅ Optional: hide WebView during load
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                binding.progressBar.visibility = View.GONE      // ✅ Hide ProgressBar
                binding.webView.visibility = View.VISIBLE       // ✅ Show WebView
            }
        }
        binding.backBtn.setOnClickListener {
            finish()
        }

        binding.webView.loadUrl("https://appyeditors.blogspot.com/2025/08/privacy-policy-super-smart-bundle.html")


    }
}