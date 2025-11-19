package com.tencent.aipinyin.ui.explorer

import android.content.Context
import com.tencent.aipinyin.core.pref.Pref
import com.tencent.aipinyin.model.explorer.ExplorerFileItem
import com.tencent.aipinyin.model.explorer.ExplorerItem
import com.tencent.aipinyin.model.explorer.ExplorerPage
import com.tencent.aipinyin.model.explorer.ExplorerProjectPage
import com.tencent.aipinyin.model.explorer.ExplorerSamplePage
import com.tencent.aipinyin.pio.PFiles.getNameWithoutExtension
import com.tencent.aipinyin.util.FileUtils
import com.tencent.aipinyin.R
import java.util.*

/**
 * Transformed by SuperMonster003 on Nov 29, 2024.
 */
object ExplorerViewHelper {

    @JvmStatic
    fun getDisplayName(context: Context, item: ExplorerItem): String {
        return when {
            item is ExplorerSamplePage && item.isRoot -> context.getString(R.string.text_sample)
            item is ExplorerPage -> item.getName()
            else -> when (item.type) {
                FileUtils.TYPE.JAVASCRIPT, FileUtils.TYPE.AUTO -> when {
                    Pref.isFileExtensionsShownForAll -> when (item) {
                        is ExplorerFileItem -> item.file.name
                        else -> item.name
                    }
                    else -> when (item) {
                        is ExplorerFileItem -> item.file.simplifiedName
                        else -> getNameWithoutExtension(item.name)
                    }
                }
                else -> when {
                    Pref.isFileExtensionsHidden -> getNameWithoutExtension(item.name)
                    else -> item.name
                }
            }
        }
    }

    @JvmStatic
    fun getIcon(item: ExplorerItem): FileUtils.TYPE.Icon {
        val type = item.type
        FileUtils.TYPE.entries.forEach { t ->
            if (t == type) {
                return t.icon
            }
        }
        // Fallback for project type match
        return when {
            item.name.equals(FileUtils.TYPE.PROJECT.typeName, ignoreCase = true) -> FileUtils.TYPE.PROJECT.icon
            else -> FileUtils.TYPE.Icon(type.typeName.substring(0, 1).uppercase(Locale.getDefault()))
        }
    }

    @JvmStatic
    fun getIconRes(page: ExplorerPage?): Int = when (page) {
        is ExplorerSamplePage -> R.drawable.ic_sample_dir
        is ExplorerProjectPage -> R.drawable.ic_project
        else -> R.drawable.ic_folder_yellow_100px
    }

}
