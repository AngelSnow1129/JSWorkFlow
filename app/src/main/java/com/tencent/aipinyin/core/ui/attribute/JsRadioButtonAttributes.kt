package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsRadioButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRadioButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RadioButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRadioButton

}