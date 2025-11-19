package com.tencent.aipinyin.runtime.api.augment.web

import com.tencent.aipinyin.core.http.MutableOkHttp
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Constructable
import com.tencent.aipinyin.runtime.exception.ShouldNeverHappenException
import com.tencent.aipinyin.util.RhinoUtils.coerceString
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable
import com.tencent.aipinyin.core.web.WebSocket as CoreWebSocket

class WebSocket(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Constructable {

    init {
        originateKeyName()
    }

    override fun construct(vararg args: Any?): Scriptable = ensureArgumentsLengthInRange(args, 1..2) {
        val javaObject = when (it.size) {
            2 -> {
                val clientArg = it[0]
                val client = if (clientArg is MutableOkHttp) clientArg else scriptRuntime.http.okhttp
                val url = coerceString(it[1])
                CoreWebSocket(scriptRuntime, client, url)
            }
            1 -> {
                val url = coerceString(it[0])
                CoreWebSocket(scriptRuntime, scriptRuntime.http.okhttp, url)
            }
            else -> throw ShouldNeverHappenException()
        }
        Context.javaToJS(javaObject, scriptRuntime.topLevelScope) as Scriptable
    }

}