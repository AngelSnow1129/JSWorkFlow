package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsChronometer
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsChronometerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ChronometerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsChronometer

}