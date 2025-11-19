package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsCheckBox
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatCheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckBox

}