package com.appyeditors.smartbundle.ui.devicecodes.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.databinding.ItemDeviceBinding
import com.appyeditors.smartbundle.ui.devicecodes.model.DeviceItem

class DeviceInfoAdapter(private val items: List<DeviceItem>) :
    RecyclerView.Adapter<DeviceInfoAdapter.DeviceViewHolder>() {

    inner class DeviceViewHolder(val binding: ItemDeviceBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeviceViewHolder {
        val binding = ItemDeviceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DeviceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DeviceViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvTitle.text = item.title
        holder.binding.tvValue.text = item.value
    }

    override fun getItemCount(): Int = items.size
}
