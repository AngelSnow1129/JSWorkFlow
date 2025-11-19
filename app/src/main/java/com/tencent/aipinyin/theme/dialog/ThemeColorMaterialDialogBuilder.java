package com.tencent.aipinyin.theme.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.afollestad.materialdialogs.MaterialDialog;

import com.afollestad.materialdialogs.Theme;
import com.tencent.aipinyin.theme.ThemeColor;
import com.tencent.aipinyin.theme.ThemeColorManager;
import com.tencent.aipinyin.theme.ThemeColorMutable;
import com.tencent.aipinyin.util.ColorUtils;

/**
 * Created by Stardust on Mar 5, 2017.
 */
public class ThemeColorMaterialDialogBuilder extends MaterialDialog.Builder implements ThemeColorMutable {
    public ThemeColorMaterialDialogBuilder(@NonNull Context context) {
        super(context);
        ThemeColorManager.add(this);
    }

    @Override
    public void setThemeColor(ThemeColor themeColor) {
        int color = ColorUtils.adjustColorForContrast(backgroundColor, themeColor.colorPrimary, 2.3);
        positiveColor(color);
        negativeColor(color);
        neutralColor(color);
    }
}
