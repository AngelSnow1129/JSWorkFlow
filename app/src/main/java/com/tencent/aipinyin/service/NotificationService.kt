package com.tencent.aipinyin.service

import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.tencent.aipinyin.core.notification.NotificationListenerService
import com.tencent.aipinyin.ui.main.drawer.ServiceItemHelper

class NotificationService(override val context: Context) : ServiceItemHelper {

    override val isRunning: Boolean
        get() = NotificationListenerService.instance != null

    override fun start(): Boolean = false.also { config() }

    override fun stop(): Boolean = false.also { config() }

    fun config() {
        context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
    }

}