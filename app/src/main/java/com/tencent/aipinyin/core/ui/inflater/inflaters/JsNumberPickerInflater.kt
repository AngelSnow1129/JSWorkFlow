package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsNumberPicker
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsNumberPickerInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : NumberPickerInflater<JsNumberPicker>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsNumberPicker> = object : ViewCreator<JsNumberPicker> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsNumberPicker {
            return JsNumberPicker(context).apply {
                minValue = 0
                maxValue = 9
            }
        }
    }

}