package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsButton

}