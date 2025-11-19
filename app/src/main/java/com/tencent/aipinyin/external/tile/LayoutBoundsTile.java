package com.tencent.aipinyin.external.tile;

import android.content.Context;
import com.tencent.aipinyin.core.accessibility.Capture;
import com.tencent.aipinyin.ui.floating.FullScreenFloatyWindow;
import com.tencent.aipinyin.ui.floating.layoutinspector.LayoutBoundsFloatyWindow;

public class LayoutBoundsTile extends LayoutInspectTileService {

    @Override
    protected FullScreenFloatyWindow onCreateWindow(Capture capture, Context context) {
        return new LayoutBoundsFloatyWindow(capture, context, true) {
            @Override
            public void close() {
                super.close();
                updateTile();
            }
        };
    }

}
