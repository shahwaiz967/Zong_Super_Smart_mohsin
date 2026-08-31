package com.appyeditors.smartbundle.ui.fourg.MainAdapters

import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.appyeditors.smartbundle.databinding.SignalwifiitemBinding
import com.appyeditors.smartbundle.ui.fourg.BaseAdaptor
import dagger.hilt.android.qualifiers.ActivityContext
import com.appyeditors.smartbundle.ui.fourg.utils.WifiDataClass
import com.appyeditors.smartbundle.ui.fourg.utils.signalStrength
import javax.inject.Inject
import kotlin.collections.get

class SignalsAdaptor @Inject constructor(@ActivityContext context: Context) :
    BaseAdaptor<WifiDataClass, SignalsAdaptor.WifiNetworkViewHolder>(context) {
    inner class WifiNetworkViewHolder(private val binding: SignalwifiitemBinding) :
        ViewHolder(binding.root) {
        fun bindItem(wifiInfo: WifiDataClass) {
            with(binding) {
                tvWifiName.text = wifiInfo.scanResult.SSID
                val progress = wifiInfo.scanResult.level.signalStrength()
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    mProgress.setProgress(progress, true)
                } else {
                    mProgress.progress = progress
                }
                tvProgress.text = "$progress %"
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WifiNetworkViewHolder {
        return WifiNetworkViewHolder(
            SignalwifiitemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return mList.currentList.size
    }

    override fun onBindViewHolder(holder: WifiNetworkViewHolder, position: Int) {
        holder.bindItem(mList.currentList[position])
    }

}