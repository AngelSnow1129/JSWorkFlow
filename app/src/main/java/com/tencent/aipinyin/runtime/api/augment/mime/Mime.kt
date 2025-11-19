package com.tencent.aipinyin.runtime.api.augment.mime

import com.tencent.aipinyin.extension.AnyExtensions.jsBrief
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Invokable
import com.tencent.aipinyin.util.RhinoUtils.coerceString

class Mime(scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override fun invoke(vararg args: Any?): JsMime = ensureArgumentsOnlyOne(args) { mimeStr ->
        // require(mimeStr is String) { "Argument mimeStr ${mimeStr.jsBrief()} for function mime must be a string" }
        JsMime(coerceString(mimeStr))
    }

}
