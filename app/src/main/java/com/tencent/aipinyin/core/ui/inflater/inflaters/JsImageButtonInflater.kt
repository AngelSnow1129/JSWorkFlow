package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsImageButton
import com.tencent.aipinyin.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on May 23, 2023.
 */
class JsImageButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ImageButtonInflater<JsImageButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsImageButton> = object : ViewCreator<JsImageButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsImageButton {
            return JsImageButton(context)
        }
    }

}