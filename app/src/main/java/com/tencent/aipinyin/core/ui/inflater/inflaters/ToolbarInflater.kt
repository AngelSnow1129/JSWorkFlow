package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import androidx.appcompat.widget.Toolbar
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class ToolbarInflater<V: Toolbar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): ViewGroupInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<Toolbar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): Toolbar {
            return Toolbar(context)
        }
    }

}
