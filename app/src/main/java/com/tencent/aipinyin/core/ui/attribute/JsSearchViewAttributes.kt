package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsSearchView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsSearchViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SearchViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSearchView

}