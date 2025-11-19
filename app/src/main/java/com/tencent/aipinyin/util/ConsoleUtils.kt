package com.tencent.aipinyin.util

import android.content.Context
import com.tencent.aipinyin.app.GlobalAppContext
import com.tencent.aipinyin.ui.log.LogActivity

object ConsoleUtils {

    @JvmStatic
    @JvmOverloads
    fun launch(context: Context? = GlobalAppContext.get()) = try {
        context?.let { LogActivity.launch(it) }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }

}