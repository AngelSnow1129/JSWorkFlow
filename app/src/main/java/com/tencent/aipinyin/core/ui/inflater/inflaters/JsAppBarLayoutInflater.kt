package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsAppBarLayout
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.R

class JsAppBarLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppBarLayoutInflater<JsAppBarLayout>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsAppBarLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsAppBarLayout {
            return View.inflate(context, R.layout.js_appbar, null) as JsAppBarLayout
        }
    }

}