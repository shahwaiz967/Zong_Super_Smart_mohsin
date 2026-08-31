package com.appyeditors.smartbundle.ui.devicecodes.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.ui.devicecodes.model.Brand
import com.appyeditors.smartbundle.R

class BrandAdapter(
    private val brands: List<Brand>,
    private val onItemClick: (Brand) -> Unit
) : RecyclerView.Adapter<BrandAdapter.BrandViewHolder>() {

    inner class BrandViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvBrand: TextView = itemView.findViewById(R.id.txtName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_brand, parent, false)
        return BrandViewHolder(view)
    }

    override fun onBindViewHolder(holder: BrandViewHolder, position: Int) {
        val brand = brands[position]
        holder.tvBrand.text = brand.name
        holder.itemView.setOnClickListener { onItemClick(brand) }
    }

    override fun getItemCount(): Int = brands.size
}
