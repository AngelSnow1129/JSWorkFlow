package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsTextView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTextView

}