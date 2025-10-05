package com.webviewapp

import android.content.Context
import android.content.pm.PackageManager

object DeviceUtils {
    fun isTV(context: Context): Boolean {
        val pm = context.packageManager
        return pm.hasSystemFeature(PackageManager.FEATURE_LEANBACK) ||
                pm.hasSystemFeature(PackageManager.FEATURE_TELEVISION)
    }
}
