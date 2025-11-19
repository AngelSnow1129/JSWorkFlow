package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsRelativeLayout
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRelativeLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RelativeLayoutInflater<JsRelativeLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsRelativeLayout> = object : ViewCreator<JsRelativeLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRelativeLayout {
            return JsRelativeLayout(context)
        }
    }

}