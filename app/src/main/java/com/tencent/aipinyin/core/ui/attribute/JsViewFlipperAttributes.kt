package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsViewFlipper
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsViewFlipperAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewFlipperAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsViewFlipper

}