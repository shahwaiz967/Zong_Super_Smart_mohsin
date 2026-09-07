package com.appyeditors.smartbundle.ui.packages.other

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ActivitySaveBalanceBinding
import com.appyeditors.smartbundle.ui.BaseActivity

class SaveBalanceActivity : BaseActivity() {


    private lateinit var binding: ActivitySaveBalanceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySaveBalanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupUI()
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.radioBtnPrepaid.isChecked = true


        binding.radioGroupType.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.radioBtnPrepaid -> {
                  binding.etCode.hint = "Enter Prepaid Code"
                }
                R.id.radioBtnPostpaid -> {
                    binding.etCode.hint = "Enter Postpaid Code"
                }
            }
        }


        binding.btnPostpaid.setOnClickListener {
            val code = binding.etCode.text.toString().trim()
            if (code.isNotEmpty()) {
                handleCode(code)
            }
        }
    }

    private fun handleCode(code: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL)
            val ussd = Uri.encode(code)
            intent.data = Uri.parse("tel:$ussd")
            startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
