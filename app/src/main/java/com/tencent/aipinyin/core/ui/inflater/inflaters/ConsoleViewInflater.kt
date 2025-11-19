package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.console.ConsoleView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class ConsoleViewInflater<V: ConsoleView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): FrameLayoutInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<ConsoleView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): ConsoleView {
            return ConsoleView(context)
        }
    }

}
