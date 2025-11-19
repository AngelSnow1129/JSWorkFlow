package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsSwitch
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsSwitchInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : SwitchCompatInflater<JsSwitch>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsSwitch> = object : ViewCreator<JsSwitch> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsSwitch {
            return JsSwitch(context)
        }
    }

}