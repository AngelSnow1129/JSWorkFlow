package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsTimePicker
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsTimePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TimePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTimePicker

}