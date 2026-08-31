package com.appyeditors.smartbundle.ui.devicecodes.ui.brand

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.ui.devicecodes.adapter.BrandAdapter
import com.appyeditors.smartbundle.ui.devicecodes.dataholder.BrandData
import com.appyeditors.smartbundle.R

class BrandActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_device_list)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })

        // Colors
//        window.statusBarColor = ContextCompat.getColor(this, R.color.bgs)
//        window.navigationBarColor = ContextCompat.getColor(this, R.color.bgs)
//        val insetsController = WindowCompat.getInsetsController(window, window.decorView)
//        insetsController.isAppearanceLightStatusBars = false
//        insetsController.isAppearanceLightNavigationBars = false


        val backImg: ImageView = findViewById(R.id.backImg)
        backImg.setOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = BrandAdapter(BrandData.brands) { brand ->
            val intent = Intent(this, BrandDetailActivity::class.java)
            intent.putExtra("brandName", brand.name)
            startActivity(intent)
        }

    }
}