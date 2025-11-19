package com.tencent.aipinyin.ui.settings

import android.content.Context
import android.util.AttributeSet
import com.tencent.aipinyin.core.pref.Pref
import com.tencent.aipinyin.theme.preference.MaterialPreference
import com.tencent.aipinyin.util.ViewUtils
import com.tencent.aipinyin.R

/**
 * Created by SuperMonster003 on May 8, 2023.
 */
class ClearUpdatesCheckedStatesPreference : MaterialPreference {

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context) : super(context)

    override fun onClick() {
        Pref.clearUpdatesCheckedStates()
        ViewUtils.showToast(context, R.string.text_updates_checked_states_cleared)
        super.onClick()
    }

}
