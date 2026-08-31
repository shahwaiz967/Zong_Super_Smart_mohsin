package com.appyeditors.smartbundle.adapter

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.constraintlayout.widget.ConstraintLayout
import android.widget.FrameLayout
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.LayoutAllPackgesBinding
import com.appyeditors.smartbundle.model.Package

class PacakagesAllAdapter(
    private val context: Context,
    private var productList: ArrayList<Package>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>(), Filterable {

    private val productListFull: ArrayList<Package> = ArrayList(productList)

    companion object {
        private const val VIEW_TYPE_ITEM = 0
        private const val VIEW_TYPE_AD = 1
        private const val AD_INTERVAL = 3 // Show an ad after every 3 items
    }

    // ── ViewHolders ──────────────────────────────────────────────────────────

    inner class ProductViewHolder(val binding: LayoutAllPackgesBinding) : RecyclerView.ViewHolder(binding.root)

    inner class AdViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nativeAdContainer: FrameLayout = itemView.findViewById(R.id.nativeAdContainer)
        val nativeAdParent: ConstraintLayout = itemView.findViewById(R.id.nativeAdParent)
    }

    // ── Adapter Methods ───────────────────────────────────────────────────────

    override fun getItemViewType(position: Int): Int {
        if (GlobalVariables.showAds && GlobalVariables.nativeInPackageLists == 1 && productList.isNotEmpty()) {
            // Show ad after every AD_INTERVAL items: e.g. indices 3, 7, 11...
            if (position > 0 && (position + 1) % (AD_INTERVAL + 1) == 0) {
                return VIEW_TYPE_AD
            }
        }
        return VIEW_TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_AD) {
            val view = LayoutInflater.from(context).inflate(R.layout.item_list_native_ad, parent, false)
            AdViewHolder(view)
        } else {
            val binding = LayoutAllPackgesBinding.inflate(LayoutInflater.from(context), parent, false)
            ProductViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is AdViewHolder) {
            AdManager.displayBannerAd(
                context      = context,
                adLayout     = holder.nativeAdContainer,
                parentLayout = holder.nativeAdParent,
                loadingText  = null,
                adType       = 4, // 4 = small native without media (loads template_nativead_two)
                bannerId     = "",
                nativeId     = GlobalVariables.nativeId
            )
        } else if (holder is ProductViewHolder) {
            val productIndex = getProductIndexForPosition(position)
            if (productIndex < 0 || productIndex >= productList.size) return

            val product = productList[productIndex]

            with(holder.binding) {
                textView1.text = product.title
                textView5.text = product.onnet
                textView6.text = product.offnet
                textView7.text = product.sms
                textView11.text = product.internet
                textView12.text = product.validity
                textView13.text = product.price
                textView13s.text = product.price
                textView17.text = product.activate
                textView18.text = product.deactivate
                textView19.text = product.status
                textView20.text = product.desc

                button1.setOnClickListener {
                    handleCode(product.activate)
                }

                button2.setOnClickListener {
                    handleCode(product.deactivate)
                }

                button3.setOnClickListener {
                    handleCode(product.status)
                }
            }
        }
    }

    override fun getItemCount(): Int {
        val originalSize = productList.size
        if (GlobalVariables.showAds && GlobalVariables.nativeInPackageLists == 1 && originalSize > 0) {
            // Calculate total items with ad slots injected
            val adsCount = originalSize / AD_INTERVAL
            return originalSize + adsCount
        }
        return originalSize
    }

    // ── Position Mapping Helpers ──────────────────────────────────────────────

    private fun getProductIndexForPosition(position: Int): Int {
        if (GlobalVariables.showAds && GlobalVariables.nativeInPackageLists == 1) {
            // Subtract the number of ads that appear before this position
            return position - (position + 1) / (AD_INTERVAL + 1)
        }
        return position
    }

    private fun handleCode(code: String?) {
        code?.let {
            if (it.contains("*")) {
                val intent = Intent(Intent.ACTION_DIAL)
                val ussd = Uri.encode(it)
                intent.data = Uri.parse("tel:$ussd")
                context.startActivity(intent)
            } else if (it.contains("Sub", true)) {
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    type = "vnd.android-dir/mms-sms"
                    putExtra("sms_body", "Sub")
                }
                context.startActivity(intent)
            }
        }
    }

    // ── Filtering ────────────────────────────────────────────────────────────

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val filteredList = ArrayList<Package>()
                if (constraint.isNullOrEmpty()) {
                    filteredList.addAll(productListFull)
                } else {
                    val filterPattern = constraint.toString().lowercase().trim()
                    for (item in productListFull) {
                        if (item.title?.lowercase()?.contains(filterPattern) == true) {
                            filteredList.add(item)
                        }
                    }
                }
                return FilterResults().apply { values = filteredList }
            }

            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                productList.clear()
                @Suppress("UNCHECKED_CAST")
                productList.addAll(results?.values as ArrayList<Package>)
                notifyDataSetChanged()
            }
        }
    }
}