package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsCalendarView
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsCalendarViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CalendarViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCalendarView

}