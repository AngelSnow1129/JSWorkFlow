package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.widget.AdapterView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AdapterViewInflater<V : AdapterView<*>>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewGroupInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
