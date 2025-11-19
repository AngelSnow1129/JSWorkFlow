package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsRatingBar
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRatingBarInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RatingBarInflater<JsRatingBar>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsRatingBar> = object : ViewCreator<JsRatingBar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRatingBar {
            return JsRatingBar(context)
        }
    }

}