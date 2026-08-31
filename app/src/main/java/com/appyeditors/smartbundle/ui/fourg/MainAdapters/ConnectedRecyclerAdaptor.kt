package com.appyeditors.smartbundle.ui.fourg.MainAdapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ConnectedwifiwifiitemBinding
import com.appyeditors.smartbundle.ui.fourg.BaseAdaptor
import com.stealthcopter.networktools.subnet.Device
import dagger.hilt.android.qualifiers.ActivityContext
import javax.inject.Inject
import kotlin.collections.get

class ConnectedRecyclerAdaptor @Inject constructor(@ActivityContext context: Context) :
    BaseAdaptor<Device, ConnectedRecyclerAdaptor.ConnectedViewHolder>(context) {
    inner class ConnectedViewHolder(private val binding: ConnectedwifiwifiitemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindItem(item: Device) {
            with(binding) {
                tvWifiName.text = item.hostname
                tvIpAddress.text = item.ip
                tvMacAddress.text = "${context.getString(R.string.mac_address)} ${item.mac}"
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConnectedViewHolder {
        return ConnectedViewHolder(
            ConnectedwifiwifiitemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return mList.currentList.size
    }

    override fun onBindViewHolder(holder: ConnectedViewHolder, position: Int) {
        holder.bindItem(mList.currentList[position])
    }

}