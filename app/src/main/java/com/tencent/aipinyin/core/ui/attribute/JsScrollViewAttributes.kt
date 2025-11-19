package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsScrollView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsScrollViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ScrollViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsScrollView

}