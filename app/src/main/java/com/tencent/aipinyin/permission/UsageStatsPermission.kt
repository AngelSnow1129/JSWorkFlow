package com.tencent.aipinyin.permission

import android.content.Context
import com.tencent.aipinyin.app.AppOps.isUsageStatsPermissionGranted
import com.tencent.aipinyin.ui.main.drawer.PermissionItemHelper
import com.tencent.aipinyin.util.IntentUtils

class UsageStatsPermission(override val context: Context) : PermissionItemHelper {

    override fun has() = isUsageStatsPermissionGranted(context)

    override fun request() = false.also { config() }

    override fun revoke() = false.also { config() }

    fun config() = IntentUtils.requestAppUsagePermission(context)

}