package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import androidx.appcompatlegacy.widget.AppCompatTextView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsTextViewLegacy
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsTextViewLegacyInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextViewLegacyInflater<JsTextViewLegacy>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in AppCompatTextView> = object : ViewCreator<AppCompatTextView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTextViewLegacy {
            return JsTextViewLegacy(context)
        }
    }

}