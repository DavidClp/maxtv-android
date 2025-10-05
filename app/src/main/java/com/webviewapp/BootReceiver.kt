package com.webviewapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            if (DeviceUtils.isTV(context)) {
                Log.d("BootReceiver", "É TV — iniciando MainActivity")
                val i = Intent(context, MainActivity::class.java)
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                context.startActivity(i)
            } else {
                Log.d("BootReceiver", "Não é TV — ignorando BOOT_COMPLETED")
            }
        }
    }
}