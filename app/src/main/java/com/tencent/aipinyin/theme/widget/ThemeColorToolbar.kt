package com.tencent.aipinyin.theme.widget

import android.content.Context
import android.util.AttributeSet
import com.tencent.aipinyin.theme.ThemeColor
import com.tencent.aipinyin.theme.ThemeColorManager
import com.tencent.aipinyin.theme.ThemeColorMutable
import com.tencent.aipinyin.ui.widget.AdaptiveTitleToolbar
import com.tencent.aipinyin.util.ViewUtils
import com.tencent.aipinyin.util.ViewUtils.applyColorFilterWith
import com.tencent.aipinyin.util.ViewUtils.onceGlobalLayout

/**
 * Created by Stardust on Mar 5, 2017.
 * Modified by SuperMonster003 as of Dec 1, 2021.
 */
open class ThemeColorToolbar : AdaptiveTitleToolbar, ThemeColorMutable {

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init()
    }

    private fun init() {
        ThemeColorManager.add(this)
    }

    override fun setThemeColor(themeColor: ThemeColor) {
        onceGlobalLayout { applyThemeColor(themeColor) }
    }

    private fun applyThemeColor(themeColor: ThemeColor) {
        val currentThemeColor = themeColor.colorPrimary
        val tintColor = ViewUtils.getDayOrNightColorByLuminance(context, currentThemeColor)

        setBackgroundColor(currentThemeColor)

        setSubtitleTextColor(tintColor)
        setTitleTextColor(tintColor)

        navigationIcon?.let { navigationIcon = it.applyColorFilterWith(tintColor) }
        collapseIcon?.let { collapseIcon = it.applyColorFilterWith(tintColor) }
        overflowIcon?.let { overflowIcon = it.applyColorFilterWith(tintColor) }
    }

}
