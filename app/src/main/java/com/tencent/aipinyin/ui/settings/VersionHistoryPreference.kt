package com.tencent.aipinyin.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.tencent.aipinyin.theme.preference.MaterialPreference

/**
 * Created by SuperMonster003 on May 1, 2025.
 */
class VersionHistoryPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() = DisplayVersionHistoriesActivity.launch(context)

}