package com.tencent.aipinyin.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.webkit.WebView
import com.tencent.aipinyin.core.ui.inflater.ResourceParser
import com.tencent.aipinyin.core.ui.inflater.ViewCreator
import com.tencent.aipinyin.runtime.ScriptRuntime

open class WebViewInflater<V: WebView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): ViewGroupInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<WebView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): WebView {
            return WebView(context)
        }
    }

}