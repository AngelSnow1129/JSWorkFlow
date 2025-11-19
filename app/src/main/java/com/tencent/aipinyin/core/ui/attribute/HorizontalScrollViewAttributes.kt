package com.tencent.aipinyin.core.ui.attribute

import android.os.Build
import android.view.View
import android.widget.HorizontalScrollView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.util.ColorUtils

open class HorizontalScrollViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : FrameLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as HorizontalScrollView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("isFillViewport", "fillViewport")) { view.isFillViewport = it.toBoolean() }
        registerAttrs(arrayOf("smoothScrollingEnabled", "enableSmoothScrolling", "isSmoothScrollingEnabled", "isSmoothScrolling")) { view.isSmoothScrollingEnabled = it.toBoolean() }

        registerAttr("leftEdgeEffectColor") {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                view.leftEdgeEffectColor = ColorUtils.parse(view, it)
            }
        }
        registerAttr("rightEdgeEffectColor") {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                view.rightEdgeEffectColor = ColorUtils.parse(view, it)
            }
        }
        registerAttr("setEdgeEffectColor") {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                view.setEdgeEffectColor(ColorUtils.parse(view, it))
            }
        }
    }

}
