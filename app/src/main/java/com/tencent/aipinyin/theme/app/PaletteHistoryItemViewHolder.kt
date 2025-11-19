package com.tencent.aipinyin.theme.app

import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tencent.aipinyin.theme.ThemeColorHelper
import com.tencent.aipinyin.util.TimeUtils
import com.tencent.aipinyin.databinding.MtColorLibraryRecyclerViewItemBinding

class PaletteHistoryItemViewHolder(itemViewBinding: MtColorLibraryRecyclerViewItemBinding) : RecyclerView.ViewHolder(itemViewBinding.root) {

    private val colorView: ImageView = itemViewBinding.color
    private val hexView: TextView = itemViewBinding.name
    private val lastUsedView: TextView = itemViewBinding.description

    fun bind(item: ColorEntities.PaletteHistory) {
        ThemeColorHelper.setBackgroundColor(colorView, item.colorInfo.colorInt)
        hexView.text = item.colorInfo.hex
        lastUsedView.text = TimeUtils.formatTimestamp(item.lastUsedTime)
    }

}