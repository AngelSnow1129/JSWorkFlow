package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsFloatingActionButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsFloatingActionButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : FloatingActionButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsFloatingActionButton

}