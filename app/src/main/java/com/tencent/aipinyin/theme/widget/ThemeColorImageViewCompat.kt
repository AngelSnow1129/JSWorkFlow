package com.tencent.aipinyin.theme.widget

import android.content.Context
import android.graphics.PorterDuff
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView
import com.tencent.aipinyin.theme.ThemeColor
import com.tencent.aipinyin.theme.ThemeColorHelper
import com.tencent.aipinyin.theme.ThemeColorManager.add
import com.tencent.aipinyin.theme.ThemeColorMutable
import com.tencent.aipinyin.util.ColorUtils
import com.tencent.aipinyin.R

/**
 * Created by Stardust on May 10, 2017.
 * Transformed by SuperMonster003 on May 15, 2023.
 */
class ThemeColorImageViewCompat : AppCompatImageView, ThemeColorMutable {

    private var mColor = 0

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
        add(this)
    }

    override fun setThemeColor(color: ThemeColor) {
        if (mColor != color.colorPrimary) {
            mColor = color.colorPrimary
            ThemeColorHelper.setThemeColorPrimary(this, true)
        }
    }

    override fun setImageResource(resId: Int) {
        super.setImageResource(resId)
        if (mColor != 0) {
            ThemeColorHelper.setThemeColorPrimary(this, true)
        }
    }

}