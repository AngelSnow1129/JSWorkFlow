package com.tencent.aipinyin.inrt.autojs

import android.app.Application
import android.content.Context
import com.tencent.aipinyin.inrt.LogActivity
import com.tencent.aipinyin.inrt.SettingsActivity
import com.tencent.aipinyin.runtime.api.AppUtils
import com.tencent.aipinyin.AutoJs as AutoJsApp

/**
 * Created by Stardust on Apr 2, 2017.
 */
class AutoJs(application: Application) : AutoJsApp(application) {

    override fun createAppUtils(context: Context): AppUtils {
        val authorityName = "${context.packageName}.fileprovider"
        return AppUtils(context, authorityName)
    }

    override fun createRuntime() = super.createRuntime().apply {
        putProperty("class.settings", SettingsActivity::class.java)
        putProperty("class.console", LogActivity::class.java)
    }

    companion object {

        val instance
            get() = AutoJsApp.instance

    }

}
