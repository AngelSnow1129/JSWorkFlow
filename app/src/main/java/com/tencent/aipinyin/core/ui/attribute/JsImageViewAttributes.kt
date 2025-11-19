package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsImageView
import com.tencent.aipinyin.runtime.ScriptRuntime

open class JsImageViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RoundedImageViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("isCircle", "circle")) { view.isCircle = true }
    }

}