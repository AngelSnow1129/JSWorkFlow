package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import android.widget.ImageButton
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class ImageButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as ImageButton

}
