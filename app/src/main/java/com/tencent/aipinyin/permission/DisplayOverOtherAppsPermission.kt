package com.tencent.aipinyin.permission

import android.content.Context
import android.os.Handler
import android.os.Looper
import ezy.assist.compat.SettingsCompat
import com.tencent.aipinyin.extension.MaterialDialogExtensions.widgetThemeColor
import com.tencent.aipinyin.ui.common.NotAskAgainDialog
import com.tencent.aipinyin.ui.enhancedfloaty.util.FloatingWindowPermissionUtil
import com.tencent.aipinyin.ui.main.drawer.PermissionItemHelper
import com.tencent.aipinyin.util.RhinoUtils.isMainThread
import com.tencent.aipinyin.util.StringUtils.key
import com.tencent.aipinyin.util.ThreadUtils
import com.tencent.aipinyin.util.ViewUtils
import com.tencent.aipinyin.R

/**
 * Created by Stardust on Jan 30, 2018.
 * Modified by SuperMonster003 as of Apr 10, 2022.
 * Transformed by SuperMonster003 on Jun 21, 2022.
 */
class DisplayOverOtherAppsPermission(override val context: Context) : PermissionItemHelper, AbleToUrge {

    override fun has() = SettingsCompat.canDrawOverlays(context)

    override fun request() = false.also { config() }

    override fun revoke() = false.also { config() }

    fun config() {
        try {
            SettingsCompat.manageDrawOverlays(context)
        } catch (e: Exception) {
            e.printStackTrace()
            FloatingWindowPermissionUtil.goToAppDetailSettings(context, context.packageName)
        }
    }

    @Throws(InterruptedException::class)
    fun waitFor() {
        if (has()) {
            return
        }
        val r = Runnable {
            toggle()
            ViewUtils.showToast(context, R.string.error_no_display_over_other_apps_permission)
        }
        if (!isMainThread()) {
            Handler(Looper.getMainLooper()).post(r)
        } else {
            r.run()
        }
        if (!ThreadUtils.wait({ has() }, 60 * 1000)) {
            ViewUtils.showToast(context, R.string.text_failed_to_grant_draw_overlays_permission, true)
        }
    }

    override fun urge() {
        NotAskAgainDialog.Builder(context, key(R.string.key_dialog_check_display_over_other_apps))
            .title(R.string.text_display_over_other_app)
            .content(
                String.format(
                    "%s\n\n%s",
                    context.getString(R.string.text_display_over_other_app_is_recommended),
                    context.getString(R.string.text_click_ok_to_go_to_access_settings),
                )
            )
            .widgetThemeColor()
            .negativeText(R.string.text_cancel)
            .negativeColorRes(R.color.dialog_button_default)
            .onNegative { dialog, _ -> dialog.dismiss() }
            .positiveText(R.string.dialog_button_confirm)
            .positiveColorRes(R.color.dialog_button_attraction)
            .onPositive { dialog, _ -> dialog.dismiss().also { config() } }
            .cancelable(false)
            .autoDismiss(false)
            .show()
    }

    override fun urgeIfNeeded() {
        if (!has()) urge()
    }

}