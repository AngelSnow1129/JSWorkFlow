package com.tencent.aipinyin.runtime.api.augment

import com.tencent.aipinyin.util.RhinoUtils.DEFAULT_CALLER

interface Invokable {

    fun invoke(vararg args: Any?): Any? = DEFAULT_CALLER

}
