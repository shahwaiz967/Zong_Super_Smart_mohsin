package com.appyeditors.smartbundle.utils

import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import com.appyeditors.smartbundle.R

fun createLoadingDialog(context: Context): AlertDialog {
    val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_ad_loading, null)
    return AlertDialog.Builder(context)
        .setView(dialogView)
        .setCancelable(false)
        .create()
}