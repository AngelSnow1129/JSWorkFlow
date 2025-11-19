package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.Spinner
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class SpinnerInflater<V : Spinner>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AbsSpinnerInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<Spinner> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): Spinner {
            return Spinner(context)
        }
    }

}
