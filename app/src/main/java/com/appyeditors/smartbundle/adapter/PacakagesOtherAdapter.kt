package com.appyeditors.smartbundle.adapter

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.model.Package1
import com.appyeditors.smartbundle.databinding.LayoutOtherPackgesBinding

class PacakagesOtherAdapter(
    private val context: Context,
    private var productList: MutableList<Package1>
) : RecyclerView.Adapter<PacakagesOtherAdapter.ProductViewHolder>() {

    private var fullList: List<Package1> = ArrayList(productList)

    /** Optional callback — if set, dial button press fires this instead of direct dial.
     *  The callback receives the USSD code and is responsible for dialing after the ad. */
    private var onDialClickListener: ((code: String) -> Unit)? = null

    fun setOnDialClickListener(listener: (code: String) -> Unit) {
        onDialClickListener = listener
    }

    inner class ProductViewHolder(val binding: LayoutOtherPackgesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = LayoutOtherPackgesBinding.inflate(LayoutInflater.from(context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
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
            if (product.shortdesc1!!.contains("*")) {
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

    override fun getItemCount(): Int = productList.size


}
