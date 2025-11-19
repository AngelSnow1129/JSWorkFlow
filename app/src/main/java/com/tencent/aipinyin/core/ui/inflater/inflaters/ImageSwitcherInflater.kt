package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.ImageSwitcher
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class ImageSwitcherInflater<V : ImageSwitcher>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewSwitcherInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<ImageSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): ImageSwitcher {
            return ImageSwitcher(context)
        }
    }

}
