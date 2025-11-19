package com.tencent.aipinyin.inrt.theme.preference

import android.content.Context
import android.util.AttributeSet
import com.tencent.aipinyin.permission.DisplayOverOtherAppsPermission
import com.tencent.aipinyin.theme.preference.ThemeColorPermissionSwitchPreference

class DisplayOverOtherAppsPermissionSwitchPreference : ThemeColorPermissionSwitchPreference {

    val perm by lazy { DisplayOverOtherAppsPermission(context) }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun has() = perm.has()

    override fun request() = perm.request()

    override fun revoke() = perm.revoke()

}