package com.appyeditors.smartbundle.ads

import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import com.appyeditors.smartbundle.R

class LoadingDialog(private val context: Context) {
    private var dialog: Dialog? = null

    fun showLoadingDialog(message: String = "Loading...") {
        if (dialog == null) {
            // Inflate the custom layout
            val view: View = LayoutInflater.from(context).inflate(R.layout.ads_loading_dialog, null)

            // Initialize dialog
            dialog = Dialog(context).apply {
                setContentView(view)
                setCancelable(false) // Prevent dismissal on back press
                window?.setBackgroundDrawableResource(android.R.color.transparent)
            }

            // Set the loading message
            view.findViewById<TextView>(R.id.loadingText).text = message
        }
        dialog?.show()
    }

    fun dismissLoadingDialog() {
        dialog?.dismiss()
        dialog = null
    }
}
