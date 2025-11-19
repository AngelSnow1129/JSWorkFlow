package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsListView
import com.tencent.aipinyin.groundwork.WrapContentLinearLayoutManager
import com.tencent.aipinyin.runtime.ScriptRuntime

open class JsListViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RecyclerViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsListView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("orientation") { view.layoutManager = WrapContentLinearLayoutManager(view.context, LinearLayoutAttributes.ORIENTATIONS[it], false) }
    }

}