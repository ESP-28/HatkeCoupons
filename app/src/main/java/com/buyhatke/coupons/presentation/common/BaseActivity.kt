package com.buyhatke.coupons.presentation.common

import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

/** Sets edge-to-edge display for all activities that extend it. */
abstract class BaseActivity : AppCompatActivity() {

    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        WindowCompat.setDecorFitsSystemWindows(window, false)
    }
}
