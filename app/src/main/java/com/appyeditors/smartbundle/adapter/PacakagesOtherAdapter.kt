package com.appyeditors.smartbundle.adapter

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.ads.AdManager
import com.appyeditors.smartbundle.ads.config.GlobalVariables
import com.appyeditors.smartbundle.databinding.LayoutAllPackgesBinding
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.databinding.LayoutOtherPackgesBinding
import com.appyeditors.smartbundle.model.AdItem
import com.appyeditors.smartbundle.model.Package
import com.appyeditors.smartbundle.model.PkgItem

class PacakagesOtherAdapter(
    private val context: Context,
    private var productList: MutableList<PkgItem>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_ITEM = 0
        private const val VIEW_TYPE_AD = 1
    }



    private var onDialClickListener: ((code: String) -> Unit)? = null

    fun setOnDialClickListener(listener: (code: String) -> Unit) {
        onDialClickListener = listener
    }

    inner class ProductViewHolder(val binding: LayoutOtherPackgesBinding) :
        RecyclerView.ViewHolder(binding.root)
    inner class AdViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nativeAdContainer: FrameLayout = itemView.findViewById(R.id.nativeAdContainer)
        val nativeAdParent: ConstraintLayout = itemView.findViewById(R.id.nativeAdParent)
    }
    override fun getItemViewType(position: Int): Int {
        if (productList[position] is AdItem) {
            return VIEW_TYPE_AD
        }
        return VIEW_TYPE_ITEM
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_AD) {
            val view = LayoutInflater.from(context).inflate(R.layout.item_list_native_ad, parent, false)
            AdViewHolder(view)
        } else {
            val binding = LayoutOtherPackgesBinding.inflate(LayoutInflater.from(context), parent, false)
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
        } else if (holder is ProductViewHolder){
            val product = productList[position] as Package1
            val b = holder.binding

            b.textViewTitle1.text = product.title1
            b.textViewShortDesc1.text = product.shortdesc1

            b.button62.setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, product.shortdesc1)
                }
                context.startActivity(Intent.createChooser(intent, "Share Via"))
            }

            b.button41.setOnClickListener {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("TextView", product.shortdesc1)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(context, "Code Copied", Toast.LENGTH_SHORT).show()
            }

            b.button52.setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    `package` = "com.whatsapp"
                    putExtra(Intent.EXTRA_TEXT, product.shortdesc1)
                }
                context.startActivity(intent)
            }

            b.button71.setOnClickListener {
                if (!product.shortdesc1.isNullOrEmpty()) {
                    val code = product.shortdesc1!!
                    if (onDialClickListener != null) {
                        // Activity intercepts → can show interstitial first
                        onDialClickListener!!.invoke(code)
                    } else {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:" + Uri.encode(code))
                        }
                        context.startActivity(intent)
                    }
                }
            }
        }

    }

    override fun getItemCount(): Int = productList.size


}
