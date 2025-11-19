package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class RecyclerViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as RecyclerView

}
