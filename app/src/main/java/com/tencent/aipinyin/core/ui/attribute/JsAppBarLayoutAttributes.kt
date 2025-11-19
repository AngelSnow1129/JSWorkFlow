package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsAppBarLayout
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsAppBarLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppBarLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsAppBarLayout

}