package com.tencent.aipinyin.theme.widget

import android.content.Context
import android.util.AttributeSet
import android.widget.CheckBox
import com.tencent.aipinyin.theme.ThemeColor
import com.tencent.aipinyin.theme.ThemeColorHelper
import com.tencent.aipinyin.theme.ThemeColorManager
import com.tencent.aipinyin.theme.ThemeColorMutable

/**
 * Created by SuperMonster003 on May 8, 2025.
 */
class ThemeColorCheckBox : CheckBox, ThemeColorMutable {

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes) {
        init()
    }

    private fun init() {
        ThemeColorManager.add(this)
    }

    override fun setThemeColor(color: ThemeColor) {
        ThemeColorHelper.setColorPrimary(this, color.colorPrimary, true)
    }

}
