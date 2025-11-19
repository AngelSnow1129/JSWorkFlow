package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsQuickContactBadge
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsQuickContactBadgeAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : QuickContactBadgeAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsQuickContactBadge

}