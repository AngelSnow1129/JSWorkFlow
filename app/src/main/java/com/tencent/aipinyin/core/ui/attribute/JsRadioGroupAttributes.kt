package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsRadioGroup
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRadioGroupAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RadioGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRadioGroup

}