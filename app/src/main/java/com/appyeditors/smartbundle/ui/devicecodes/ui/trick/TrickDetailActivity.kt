package com.appyeditors.smartbundle.ui.devicecodes.ui.trick

import android.os.Bundle
import android.view.View
import android.view.animation.AlphaAnimation
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.appyeditors.smartbundle.R

class TrickDetailActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_tips_detail)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })

        val backImg: ImageView = findViewById(R.id.backImg)
        backImg.setOnClickListener { finish() }

        val titleView: TextView = findViewById(R.id.titleTv)
        val descriptionView: TextView = findViewById(R.id.descpTv)
      //  val iconView: ImageView = findViewById(R.id.tipDetailIcon)

        val title = intent.getStringExtra("tip_title")
        val description = intent.getStringExtra("tip_description")
        //val iconResId = intent.getIntExtra("tip_icon", R.drawable.ic_launcher_foreground)

        titleView.text = title
        descriptionView.text = description
        //iconView.setImageResource(iconResId)


    }
}