package com.appyeditors.smartbundle.ui.devicecodes.ui.device

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.ui.devicecodes.adapter.DeviceInfoAdapter
import com.appyeditors.smartbundle.databinding.ActivityDeviceInfoBinding
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ui.devicecodes.model.DeviceItem

class DeviceInfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeviceInfoBinding
    private lateinit var adapter: DeviceInfoAdapter

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        binding = ActivityDeviceInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })


        // Prepare list of device info
        val deviceList = listOf(
            DeviceItem("Model", Build.MODEL),
            DeviceItem("ID", Build.ID),
            DeviceItem("Manufacture", Build.MANUFACTURER),
            DeviceItem("Brand", Build.BRAND),
            DeviceItem("Type", Build.TYPE),
            DeviceItem("User", Build.USER),
            DeviceItem("Base", Build.VERSION.BASE_OS ?: "Unknown"),
            DeviceItem("Incrementa", Build.VERSION.INCREMENTAL),
            DeviceItem("SDK", Build.VERSION.SDK_INT.toString()),
            DeviceItem("Board", Build.BOARD),
            DeviceItem("Host", Build.HOST),
            DeviceItem("Fingerprint", Build.FINGERPRINT),
            DeviceItem("Version C", Build.VERSION.RELEASE),
            DeviceItem("Kernel", System.getProperty("os.version") ?: "Unknown"),
//            DeviceItem("Serial Number", Build.getSerial()) // May require permission on Android 10+
        )
        val backImg: ImageView = findViewById(R.id.backImg)
        backImg.setOnClickListener { finish() }

        // Setup RecyclerView
        adapter = DeviceInfoAdapter(deviceList)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

    }
}
