package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsVideoView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsVideoViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : VideoViewInflater<JsVideoView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsVideoView> = object : ViewCreator<JsVideoView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsVideoView {
            return JsVideoView(context)
        }
    }

}