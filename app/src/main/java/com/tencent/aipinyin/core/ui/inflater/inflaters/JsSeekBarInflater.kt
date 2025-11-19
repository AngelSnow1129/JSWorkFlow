package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsSeekBar
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsSeekBarInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : SeekBarInflater<JsSeekBar>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsSeekBar> = object : ViewCreator<JsSeekBar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsSeekBar {
            return JsSeekBar(context)
        }
    }

}