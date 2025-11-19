package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsCheckBox
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCheckBoxInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppCompatCheckBoxInflater<JsCheckBox>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsCheckBox> = object : ViewCreator<JsCheckBox> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCheckBox {
            return JsCheckBox(context)
        }
    }

}