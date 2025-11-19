package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatCheckBox
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AppCompatCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatCheckBox

}
