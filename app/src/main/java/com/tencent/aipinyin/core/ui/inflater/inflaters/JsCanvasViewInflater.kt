package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.widget.JsCanvasView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

/**
 * Created by Stardust on Mar 16, 2018.
 */
class JsCanvasViewInflater(private val scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextureViewInflater<JsCanvasView>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsCanvasView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCanvasView {
            return JsCanvasView(context).apply { initWithScriptRuntime(scriptRuntime) }
        }
    }

}