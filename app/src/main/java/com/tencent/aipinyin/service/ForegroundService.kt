package com.tencent.aipinyin.service

import android.content.Context
import android.content.Intent
import android.os.Build
import com.tencent.aipinyin.external.foreground.MainActivityForegroundService
import com.tencent.aipinyin.ui.main.drawer.ServiceItemHelper
import com.tencent.aipinyin.util.ForegroundServiceUtils

class ForegroundService(override val context: Context) : ServiceItemHelper {

    private val mClassName = MainActivityForegroundService::class.java

    override val isRunning
        get() = ForegroundServiceUtils.isRunning(context, mClassName)

    override fun start() = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O -> {
            context.startForegroundService(Intent(context, mClassName)) != null
        }
        else -> context.startService(Intent(context, mClassName)) != null
    }

    override fun stop() = context.stopService(Intent(context, mClassName))

}