package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsQuickContactBadge
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.R

class JsQuickContactBadgeInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : QuickContactBadgeInflater<JsQuickContactBadge>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsQuickContactBadge> = object : ViewCreator<JsQuickContactBadge> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsQuickContactBadge {
            return (View.inflate(context, R.layout.js_quickcontactbadge, null) as JsQuickContactBadge).apply {
                setImageToDefault()
            }
        }
    }

}