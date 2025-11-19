package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsSeekBar
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsSeekBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SeekBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSeekBar

}
