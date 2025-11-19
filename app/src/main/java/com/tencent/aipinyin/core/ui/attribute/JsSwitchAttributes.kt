package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsSwitch
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsSwitchAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SwitchCompatAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSwitch

}