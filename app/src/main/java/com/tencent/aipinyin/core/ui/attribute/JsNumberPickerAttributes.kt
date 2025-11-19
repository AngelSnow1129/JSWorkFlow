package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsNumberPicker
import com.tencent.aipinyin.runtime.ScriptRuntime

open class JsNumberPickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : NumberPickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsNumberPicker

}