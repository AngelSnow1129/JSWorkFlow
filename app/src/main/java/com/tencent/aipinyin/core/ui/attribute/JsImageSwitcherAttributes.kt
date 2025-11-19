package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsImageSwitcher
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsImageSwitcherAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageSwitcherAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageSwitcher

}