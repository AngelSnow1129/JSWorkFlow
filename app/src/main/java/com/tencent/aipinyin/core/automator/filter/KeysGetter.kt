package com.tencent.aipinyin.core.automator.filter

import com.tencent.aipinyin.core.automator.UiObject

/**
 * Created by SuperMonster003 on Jun 10, 2022.
 */
 
interface KeysGetter {

    fun getKeys(nodeInfo: UiObject): List<CharSequence?>
    
}
