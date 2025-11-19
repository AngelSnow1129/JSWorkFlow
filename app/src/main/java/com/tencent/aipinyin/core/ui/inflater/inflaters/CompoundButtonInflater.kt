package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.widget.CompoundButton
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class CompoundButtonInflater<V : CompoundButton>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ButtonInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
