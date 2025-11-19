package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsTextViewLegacy
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsTextViewLegacyAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatTextViewLegacyAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTextViewLegacy

}