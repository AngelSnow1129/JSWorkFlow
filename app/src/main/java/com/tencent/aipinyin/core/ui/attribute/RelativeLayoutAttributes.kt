package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import android.widget.RelativeLayout
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.util.Gravities
import com.tencent.aipinyin.runtime.ScriptRuntime

open class RelativeLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as RelativeLayout

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("gravity") { view.gravity = Gravities.parse(it) }
        registerAttr("horizontalGravity") { view.setHorizontalGravity(Gravities.parse(it)) }
        registerAttr("verticalGravity") { view.setVerticalGravity(Gravities.parse(it)) }
    }

}
