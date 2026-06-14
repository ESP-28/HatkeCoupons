package com.buyhatke.coupons

import android.app.Application
import android.util.Log
import com.buyhatke.coupons.util.CrashReporter
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class HatkeCouponsApp : Application() {

    override fun onCreate() {
        super.onCreate()
        CrashReporter.install(this)
        Log.i(TAG, "HatkeCoupons started — v${BuildConfig.VERSION_NAME}")
    }

    companion object {
        private const val TAG = "HatkeCouponsApp"
    }
}
