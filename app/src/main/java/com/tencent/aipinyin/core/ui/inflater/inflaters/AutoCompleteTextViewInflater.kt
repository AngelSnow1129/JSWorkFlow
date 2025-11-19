package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.AutoCompleteTextView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AutoCompleteTextViewInflater<V : AutoCompleteTextView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : EditTextInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<AutoCompleteTextView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): AutoCompleteTextView {
            return AutoCompleteTextView(context)
        }
    }

}
