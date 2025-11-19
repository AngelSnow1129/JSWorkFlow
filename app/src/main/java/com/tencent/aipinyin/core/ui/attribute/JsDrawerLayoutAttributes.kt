package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsDrawerLayout
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsDrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DrawerLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDrawerLayout

}