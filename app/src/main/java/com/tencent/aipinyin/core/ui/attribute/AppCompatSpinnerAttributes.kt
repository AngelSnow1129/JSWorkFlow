package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import androidx.appcompat.widget.AppCompatSpinner
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AppCompatSpinnerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SpinnerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatSpinner

}
