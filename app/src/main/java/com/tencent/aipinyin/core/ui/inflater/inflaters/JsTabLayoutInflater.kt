package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsTabLayout
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.R

/**
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsTabLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TabLayoutInflater<JsTabLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTabLayout> = object : ViewCreator<JsTabLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTabLayout {
            return View.inflate(context, R.layout.js_tablayout, null) as JsTabLayout
        }
    }

}