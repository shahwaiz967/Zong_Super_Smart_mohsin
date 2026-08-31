package com.appyeditors.smartbundle.ui.fourg.MainAdapters

import android.content.Context
import android.net.wifi.ScanResult
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R

class WifiRecyclerViewAdapter(
    private val context: Context,
    private val wifiList: List<ScanResult>,
    private val connectedSSID: String
) : RecyclerView.Adapter<WifiRecyclerViewAdapter.WifiViewHolder>() {

    class WifiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val wifiName: TextView = itemView.findViewById(R.id.tvWifiName)
        val wifiStatus: TextView = itemView.findViewById(R.id.tvWifiStatus)
        val wifiImage: ImageView = itemView.findViewById(R.id.imgWifiStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WifiViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.near_by_wifi_item, parent, false)
        return WifiViewHolder(view)
    }

    override fun onBindViewHolder(holder: WifiViewHolder, position: Int) {
        val wifi = wifiList[position]

        // Set Wi-Fi name
        holder.wifiName.text = wifi.SSID

        // Check if it's the connected Wi-Fi
        if (wifi.SSID == connectedSSID) {
            holder.wifiStatus.text = "Connected"
            holder.wifiImage.setImageResource(R.drawable.connected_wifi_icon)
        } else {
            holder.wifiStatus.text = "Saved"
            holder.wifiImage.setImageResource(R.drawable.not_connected_wifi_icon)
        }
    }

    override fun getItemCount(): Int {
        return wifiList.size
    }
}