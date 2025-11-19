package com.tencent.aipinyin.core.automator.filter

import com.tencent.aipinyin.core.automator.UiObject

/**
 * Created by Stardust on Mar 9, 2017.
 */
interface Filter {

    fun filter(node: UiObject): Boolean

}
