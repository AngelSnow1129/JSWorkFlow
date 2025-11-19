package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsScrollView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsScrollViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ScrollViewInflater<JsScrollView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsScrollView> = object : ViewCreator<JsScrollView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsScrollView {
            return JsScrollView(context)
        }
    }

}