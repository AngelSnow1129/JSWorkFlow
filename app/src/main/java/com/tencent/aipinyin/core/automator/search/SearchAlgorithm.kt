package com.tencent.aipinyin.core.automator.search

import com.tencent.aipinyin.core.automator.UiObject
import com.tencent.aipinyin.core.automator.filter.Filter

interface SearchAlgorithm {

    fun search(root: UiObject, filter: Filter, limit: Int = Int.MAX_VALUE): ArrayList<UiObject>

}