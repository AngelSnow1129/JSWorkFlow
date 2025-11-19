package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import android.widget.Space
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class SpaceAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as Space

}
