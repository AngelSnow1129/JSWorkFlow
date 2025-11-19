package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsRatingBar
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRatingBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RatingBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRatingBar

}