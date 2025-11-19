package com.tencent.aipinyin.core.ui.attribute

import android.view.View
import androidx.drawerlayout.widget.DrawerLayout
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.runtime.ScriptRuntime

open class DrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as DrawerLayout

}
