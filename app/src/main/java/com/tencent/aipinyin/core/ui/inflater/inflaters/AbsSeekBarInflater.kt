package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.widget.AbsSeekBar
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AbsSeekBarInflater<V : AbsSeekBar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ProgressBarInflater<V>(scriptRuntime, resourceParser) {
    // Empty inflater.
}
