package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.makeramen.roundedimageview.RoundedImageView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class RoundedImageViewInflater<V : RoundedImageView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ImageViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<RoundedImageView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): RoundedImageView {
            return RoundedImageView(context)
        }
    }

}
