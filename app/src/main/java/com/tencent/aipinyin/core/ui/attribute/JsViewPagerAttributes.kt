package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsViewPager
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsViewPagerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewPagerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsViewPager

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("titles") {
            view.setTitles(parseAttrValue(it).toTypedArray())
            view.adapter?.notifyDataSetChanged()
        }
    }

}