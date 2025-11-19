package com.tencent.aipinyin.runtime.api.augment.automator

import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Constructable
import com.tencent.aipinyin.runtime.exception.WrappedIllegalArgumentException
import com.tencent.aipinyin.util.RootUtils
import org.mozilla.javascript.Scriptable

@Suppress("unused")
class RootAutomator(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Constructable {

    init {
        originateKeyName()
    }

    override fun construct(vararg args: Any?): Scriptable = ensureArgumentsAtMost(args, 1) {
        if (!RootUtils.isRootAvailable()) {
            throw RuntimeException("$key must be instantiated with root access")
        }
        when (it.size) {
            0 -> RootAutomatorNativeObject(scriptRuntime)
            1 -> RootAutomatorNativeObject(scriptRuntime, it[0])
            else -> throw WrappedIllegalArgumentException("Invalid arguments length ${it.size} for $key constructor")
        }
    }

}
