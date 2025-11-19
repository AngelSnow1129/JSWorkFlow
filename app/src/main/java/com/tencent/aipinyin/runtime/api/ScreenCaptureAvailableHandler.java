package com.tencent.aipinyin.runtime.api;

import android.content.Context;
import android.media.Image;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.aipinyin.core.floaty.BaseResizableFloatyWindow;
import com.tencent.aipinyin.core.image.capture.ScreenCapturer;
import com.tencent.aipinyin.runtime.ScriptRuntime;

/**
 * Created by SuperMonster003 on Dec 18, 2023.
 */
// @Reference to Auto.js Pro 9.3.11 by SuperMonster003 on Dec 18, 2023.
public record ScreenCaptureAvailableHandler(ScriptRuntime scriptRuntime, Images.OnScreenCaptureAvailableListener listener) implements BaseResizableFloatyWindow.ViewSupplier, ScreenCapturer.OnScreenCaptureAvailableListener {

    @NonNull
    @Override
    public View inflate(@Nullable Context context, @Nullable ViewGroup parent) {
        return (View) this.listener;
    }

    @Override
    public void onCaptureAvailable(Image image) {
        Images.setImageCaptureCallback(scriptRuntime, listener, image);
    }
}
