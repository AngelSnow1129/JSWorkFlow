package com.tencent.aipinyin.permission

import android.content.Context
import com.tencent.aipinyin.app.AppOps.isProjectMediaAccessGranted
import com.tencent.aipinyin.permission.Base.PROJECT_MEDIA_PERMISSION
import com.tencent.aipinyin.ui.main.drawer.CommandBasedPermissionItemHelper
import com.tencent.aipinyin.ui.main.drawer.IPermissionItem.Companion.ACTION

class MediaProjectionPermission(override val context: Context) : CommandBasedPermissionItemHelper {

    override fun has() = isProjectMediaAccessGranted(context)

    override fun getCommand(action: ACTION): String {
        val actionString = when (action) {
            ACTION.REQUEST -> "allow"
            ACTION.REVOKE -> "ignore"
        }
        return "appops set ${context.packageName} $PROJECT_MEDIA_PERMISSION $actionString"
    }

}