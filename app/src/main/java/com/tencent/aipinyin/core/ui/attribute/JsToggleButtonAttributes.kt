package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsToggleButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsToggleButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ToggleButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsToggleButton

}