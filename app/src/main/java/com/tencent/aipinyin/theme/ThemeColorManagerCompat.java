package com.tencent.aipinyin.theme;

import androidx.core.content.ContextCompat;

import com.tencent.aipinyin.app.GlobalAppContext;
import com.tencent.aipinyin.R;

/**
 * Created by Stardust on Mar 12, 2017.
 */
public class ThemeColorManagerCompat {

    public static int getColorPrimary() {
        int color = ThemeColorManager.getColorPrimary();
        return color == 0 ? ContextCompat.getColor(GlobalAppContext.get(), R.color.colorPrimary) : color;
    }

}