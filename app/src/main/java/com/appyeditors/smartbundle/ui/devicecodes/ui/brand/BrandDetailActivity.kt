package com.appyeditors.smartbundle.ui.devicecodes.ui.brand

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ui.devicecodes.adapter.CodeAdapter
import com.appyeditors.smartbundle.ui.devicecodes.dataholder.BrandData

class BrandDetailActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CodeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_brand_detail)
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


        val brandName = intent.getStringExtra("brandName")
        val brand = BrandData.brands.find { it.name == brandName }

        val tvTitle: TextView = findViewById(R.id.tvTitle)
        tvTitle.text = "$brandName Codes"

        recyclerView = findViewById(R.id.recyclerViewCodes)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CodeAdapter(brand?.codes ?: emptyList())
        recyclerView.adapter = adapter

    }
}