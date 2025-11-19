package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.VideoView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class VideoViewInflater<V : VideoView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : SurfaceViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<VideoView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): VideoView {
            return VideoView(context)
        }
    }

}
