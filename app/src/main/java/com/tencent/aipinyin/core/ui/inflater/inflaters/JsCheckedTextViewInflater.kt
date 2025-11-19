package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.widget.JsCheckedTextView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCheckedTextViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : CheckedTextViewInflater<JsCheckedTextView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsCheckedTextView> = object : ViewCreator<JsCheckedTextView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCheckedTextView {
            return JsCheckedTextView(context)
        }
    }

}