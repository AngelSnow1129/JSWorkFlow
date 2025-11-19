package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsDatePicker
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsDatePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DatePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDatePicker

}