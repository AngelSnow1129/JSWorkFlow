package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import android.widget.VideoView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.util.Strings
import com.tencent.aipinyin.runtime.ScriptRuntime

open class VideoViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SurfaceViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as VideoView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("videoPath", "path", "src")) { view.setVideoPath(Strings.parsePath(view, it) ?: return@registerAttrs) }
    }

}
