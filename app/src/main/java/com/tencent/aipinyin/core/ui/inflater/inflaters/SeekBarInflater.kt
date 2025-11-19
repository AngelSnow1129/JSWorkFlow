package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.SeekBar
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.inflater.util.Res
import com.tencent.aipinyin.runtime.ScriptRuntime

open class SeekBarInflater<V : SeekBar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AbsSeekBarInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<SeekBar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): SeekBar {
            fun hasTrueAttr(name: String) = attrs["android:$name"] == "true"

            attrs["style"]?.let { return SeekBar(context, null, 0, Res.parseStyle(context, it)) }

            if (hasTrueAttr("isMaterial") || hasTrueAttr("materialStyle") || hasTrueAttr("isMaterialStyle")) {
                return SeekBar(context, null, 0, android.R.style.Widget_Material_SeekBar)
            }
            return SeekBar(context)
        }
    }
}
