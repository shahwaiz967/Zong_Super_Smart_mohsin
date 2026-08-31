package com.appyeditors.smartbundle.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.appyeditors.smartbundle.R
import com.appyeditors.smartbundle.databinding.ItemIntroInfoBinding
import com.appyeditors.smartbundle.model.IntroItem

class IntroInfoOneAdapter(
    private val items: List<IntroItem>,
    private val onItemSelected: (IntroItem, Int) -> Unit
) : RecyclerView.Adapter<IntroInfoOneAdapter.IntroOneViewHolder>() {

    private var selectedPosition = 0

    inner class IntroOneViewHolder(private val binding: ItemIntroInfoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            val item = items[position]
            binding.itemTitle.text = item.title
            binding.itemDescription.text = item.description

            val isSelected = (position == selectedPosition)
            binding.checkIcon.setImageResource(
                if (isSelected)
                    R.drawable.checkbox_checked
                else
                    R.drawable.checkbox_unchecked
            )
            binding.itemLayout.setBackgroundResource(
                if (isSelected)
                    R.drawable.bg_language_item_selected
                else
                    R.drawable.bg_language_item
            )

            binding.itemLayout.setOnClickListener {
                val previousPosition = selectedPosition
                val currentPosition = bindingAdapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {
                    selectedPosition = currentPosition
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectedPosition)
                    onItemSelected(items[selectedPosition], selectedPosition)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IntroOneViewHolder {
        val binding = ItemIntroInfoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IntroOneViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: IntroOneViewHolder, position: Int) {
        holder.bind(position)
    }

    fun getSelectedItem(): IntroItem? {
        return if (selectedPosition in items.indices) items[selectedPosition] else null
    }

}