package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.widget.AbsSpinner
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AbsSpinnerInflater<V : AbsSpinner>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AdapterViewInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
