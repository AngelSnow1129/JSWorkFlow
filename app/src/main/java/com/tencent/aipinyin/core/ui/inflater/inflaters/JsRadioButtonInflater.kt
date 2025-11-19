package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.RadioButton
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsRadioButton
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsRadioButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RadioButtonInflater(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in RadioButton> = object : ViewCreator<RadioButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRadioButton {
            return JsRadioButton(context)
        }
    }

}