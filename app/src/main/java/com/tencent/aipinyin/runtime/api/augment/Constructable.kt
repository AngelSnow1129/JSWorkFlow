package com.tencent.aipinyin.runtime.api.augment

import com.tencent.aipinyin.util.RhinoUtils.DEFAULT_CONSTRUCTOR

interface Constructable {

    fun construct(vararg args: Any?): Any? = DEFAULT_CONSTRUCTOR

}
