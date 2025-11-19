package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.widget.JsEditText
import com.tencent.aipinyin.runtime.ScriptRuntime

class JsEditTextAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : EditTextAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsEditText

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("selectAll") {
            if (view.text.isNotEmpty() && it.toBoolean()) {
                view.requestFocus()
                view.selectAll()
            }
        }
        registerAttr("extendsSelection") {
            if (view.text.isNotEmpty()) {
                view.requestFocus()
                view.extendSelection(it.toInt())
            }
        }
        registerAttr("setSelection") {
            if (view.text.isEmpty()) {
                return@registerAttr
            }
            if (it.matches(Regex("[+-]?\\d+(\\.\\d+)?"))) {
                view.requestFocus()
                return@registerAttr view.setSelection(it.toInt())
            }
            if (it.matches(Regex("[+-]?\\d+(\\.\\d+)?[,\\s]+[+-]?\\d+(\\.\\d+)?"))) {
                view.requestFocus()
                val (startIndex, stopIndex) = it.split(Regex("[,\\s]+"))
                return@registerAttr view.setSelection(startIndex.toInt(), stopIndex.toInt())
            }
            throw Exception("Cannot resolve attr { name: setSelection, value: $it }")
        }

    }

}