package com.tencent.aipinyin.runtime.api.augment.recorder

import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Invokable

class Recorder(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override fun invoke(vararg args: Any?): Double = ensureArgumentsAtMost(args, 2) {
        val (key, timestamp) = it
        scriptRuntime.recorder.shortcut(key, timestamp)
    }

}