package com.appyeditors.smartbundle.ui.devicecodes.adapter


import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.ui.devicecodes.model.Tip
import com.appyeditors.smartbundle.ui.devicecodes.ui.trick.TrickDetailActivity
import com.appyeditors.smartbundle.R

class TrickAdapter(private val tipList: List<Tip>) :
    RecyclerView.Adapter<TrickAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tipIcon: ImageView = itemView.findViewById(R.id.imageView)
        val tipTitle: TextView = itemView.findViewById(R.id.tip_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tipList[position]
        holder.tipIcon.setImageResource(tip.icon)
        holder.tipTitle.text = tip.title

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, TrickDetailActivity::class.java)
            intent.putExtra("tip_title", tip.title)
            intent.putExtra("tip_description", tip.description)
//            intent.putExtra("tip_icon", tip.iconResId)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = tipList.size
}
