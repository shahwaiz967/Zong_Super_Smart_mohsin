package com.appyeditors.smartbundle.ui.devicecodes.utils

import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.WindowManager
import androidx.appcompat.app.AlertDialog
import com.appyeditors.smartbundle.R

fun createLoadingDialog(context: Context): AlertDialog {
    val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_ad_loading, null)

    val dialog = AlertDialog.Builder(context)
        .setView(dialogView)
        .setCancelable(false)
        .create()

    dialog.setOnShowListener {
        dialog.window?.apply {
            // Wrap content instead of fullscreen
            setLayout(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
            // Center the dialog
            setGravity(Gravity.CENTER)
            // Optional: make background transparent if your layout has rounded corners
            setBackgroundDrawableResource(android.R.color.transparent)
        }
    }

    return dialog
}
