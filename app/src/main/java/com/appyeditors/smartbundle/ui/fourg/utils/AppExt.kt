package com.appyeditors.smartbundle.ui.fourg.utils

import android.R
import android.content.Context
import android.content.Intent
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.core.view.isGone
import androidx.core.view.isInvisible
import androidx.core.view.isVisible

fun Context.showCustomToast(m:String){
    Toast.makeText(this, m, Toast.LENGTH_SHORT).show()
}

fun Context.newScreen(c:Class<*>){
    startActivity(Intent(this,c))
}

fun View.beGone() {
    if (this.isVisible || this.isInvisible) {
        this.startAnimation(AnimationUtils.loadAnimation(context, R.anim.fade_out))
        this.visibility = View.GONE
    }
}

fun View.beVisible() {
    if (this.isGone || this.isInvisible) {
        this.startAnimation(AnimationUtils.loadAnimation(context, R.anim.fade_in))
        this.visibility = View.VISIBLE
    }
}

fun View.beInVisible() {
    if (this.isGone || this.isVisible) {
        this.startAnimation(AnimationUtils.loadAnimation(context, R.anim.fade_out))
        this.visibility = View.INVISIBLE
    }
}
