package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import androidx.appcompatlegacy.widget.AppCompatTextView
import com.tencent.aipinyin.runtime.ScriptRuntime

open class AppCompatTextViewLegacyAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppCompatTextView

}
