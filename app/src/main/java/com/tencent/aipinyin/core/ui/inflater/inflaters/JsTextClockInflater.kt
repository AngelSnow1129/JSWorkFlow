package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsTextClock
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.R

/**
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsTextClockInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextClockInflater<JsTextClock>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTextClock> = object : ViewCreator<JsTextClock> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTextClock {
            return View.inflate(context, R.layout.js_textclock, null) as JsTextClock
        }
    }

}