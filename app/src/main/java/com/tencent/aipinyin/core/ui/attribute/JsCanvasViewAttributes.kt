package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.widget.JsCanvasView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCanvasViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TextureViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCanvasView

}