package com.tencent.aipinyin.core.automator.filter

import com.tencent.aipinyin.core.automator.UiObject

/**
 * Created by Stardust on Mar 9, 2017.
 */
interface KeyGetter {

    fun getKey(nodeInfo: UiObject): String?

}
