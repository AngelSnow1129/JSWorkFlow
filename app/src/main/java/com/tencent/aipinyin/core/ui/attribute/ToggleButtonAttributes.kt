package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import android.widget.ToggleButton
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.util.Strings
import com.tencent.aipinyin.runtime.ScriptRuntime

open class ToggleButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CompoundButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as ToggleButton

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("textOff") { view.textOff = Strings.parse(view, it) }
        registerAttr("textOn") { view.textOn = Strings.parse(view, it) }
    }

}
