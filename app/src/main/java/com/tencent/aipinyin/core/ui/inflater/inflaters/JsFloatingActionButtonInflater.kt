package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsFloatingActionButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsFloatingActionButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : FloatingActionButtonInflater<JsFloatingActionButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsFloatingActionButton> = object : ViewCreator<JsFloatingActionButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsFloatingActionButton {
            return JsFloatingActionButton(context)
        }
    }

}