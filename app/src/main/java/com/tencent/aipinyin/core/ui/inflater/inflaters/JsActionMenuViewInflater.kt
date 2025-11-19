package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.graphics.Color
import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.core.ui.widget.JsActionMenuView
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.R
import com.tencent.aipinyin.databinding.JsToolbarBinding

class JsActionMenuViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ActionMenuViewInflater<JsActionMenuView>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsActionMenuView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsActionMenuView {
            val amv = View.inflate(context, R.layout.js_actionmenuview, null) as JsActionMenuView

            val toolbar = JsToolbarBinding.inflate(LayoutInflater.from(context)).toolbar

            // FIXME by SuperMonster003 on Jun 7, 2023.
            //  ! Doesn't work.
            //  ! zh-CN: 不起作用.
            @Suppress("DEPRECATION")
            toolbar.overflowIcon?.setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN)

            return amv
        }
    }

}