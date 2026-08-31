package com.appyeditors.smartbundle.ui.fourg

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView

abstract class BaseAdaptor<T : Any, viewHolder : RecyclerView.ViewHolder>(protected val context: Context) :
    RecyclerView.Adapter<viewHolder>() {
    var onClick: ((T, Int, View) -> Unit?)? = null

    inner class DifferCallBack : DiffUtil.ItemCallback<T>() {
        override fun areItemsTheSame(oldItem: T, newItem: T): Boolean {
            return oldItem == newItem
        }

        @SuppressLint("DiffUtilEquals")
        override fun areContentsTheSame(oldItem: T, newItem: T): Boolean {
            return oldItem == newItem
        }

        override fun getChangePayload(oldItem: T, newItem: T): Any? {
            return super.getChangePayload(oldItem, newItem)
        }

    }

    fun removeItem(position: Int) {
        if (position != -1) {
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, mList.currentList.size)
        }
    }

    protected val mList = AsyncListDiffer(this, DifferCallBack())

    fun submitData(list: List<T>) {
        mList.submitList(list)
    }
}