package com.appyeditors.smartbundle.ui.devicecodes.adapter

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.ui.devicecodes.model.CodeDetail
import androidx.core.net.toUri
import com.appyeditors.smartbundle.R

// CodeAdapter.kt
class CodeAdapter(
    private val codes: List<CodeDetail>
) : RecyclerView.Adapter<CodeAdapter.CodeViewHolder>() {

    inner class CodeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val code = itemView.findViewById<TextView>(R.id.codeTv)
        val desc = itemView.findViewById<TextView>(R.id.codedescpTv)
        val btnCopy = itemView.findViewById<ImageView>(R.id.copyImg)
        val btnShare = itemView.findViewById<ImageView>(R.id.shareImg)
        val dealImg = itemView.findViewById<ImageView>(R.id.dealImg)
        val whatImg = itemView.findViewById<ImageView>(R.id.whatImg)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_brand_codes, parent, false)
        return CodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: CodeViewHolder, position: Int) {
        val item = codes[position]
        holder.code.text = item.code
        holder.desc.text = item.description

        // Copy
        holder.btnCopy.setOnClickListener {
            val clipboard = holder.itemView.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("code", item.code))
            Toast.makeText(holder.itemView.context, "Copied: ${item.code}", Toast.LENGTH_SHORT).show()
        }

        // Share
        holder.btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "${item.code} - ${item.description}")
            holder.itemView.context.startActivity(Intent.createChooser(intent, "Share via"))
        }

        holder.dealImg.setOnClickListener {
            val ussdCode = item.code   // your code here

            val dialCode = "tel:$ussdCode"

            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = dialCode.toUri()
            holder.itemView.context.startActivity(intent)
        }


        holder.whatImg.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "${item.code} - ${item.description}")
            holder.itemView.context.startActivity(Intent.createChooser(intent, "Share via"))


        }

    }

    override fun getItemCount() = codes.size
}

