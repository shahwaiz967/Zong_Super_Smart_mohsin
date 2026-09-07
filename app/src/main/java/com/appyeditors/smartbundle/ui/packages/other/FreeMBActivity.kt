package com.appyeditors.smartbundle.ui.packages.other

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesOtherAdapter
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.ads.managers.InterstitialManager
import com.appyeditors.smartbundle.databinding.ActivityFreeMbactivityBinding
import com.appyeditors.smartbundle.databinding.ActivityOtherBinding
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.model.PkgItem
import com.appyeditors.smartbundle.ui.BaseActivity

class FreeMBActivity : BaseActivity() {

    private lateinit var binding: ActivityFreeMbactivityBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

         binding = ActivityFreeMbactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnNewSimActivate.setOnClickListener {
            handleCode("*10#")
        }

        binding.btnSimLagaoActivate.setOnClickListener {
            handleCode("*2244#")
        }
    }

    private fun handleCode(code: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        val ussd = Uri.encode(code)
        intent.data = Uri.parse("tel:$ussd")
        startActivity(intent)
    }
}