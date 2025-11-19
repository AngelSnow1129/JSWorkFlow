package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsCardView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCardViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CardViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCardView

}