package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsLinearLayout
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsLinearLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : LinearLayoutInflater<JsLinearLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsLinearLayout> = object : ViewCreator<JsLinearLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsLinearLayout {
            return JsLinearLayout(context)
        }
    }

}