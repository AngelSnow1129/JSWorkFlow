package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsImageButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsImageButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageButton

}