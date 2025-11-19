package com.tencent.aipinyin.core.opencv;

import com.tencent.aipinyin.core.cleaner.ICleaner;
import com.tencent.aipinyin.runtime.api.Images;

/**
 * Created by SuperMonster003 on Jan 5, 2024.
 */
// @Reference to Auto.js Pro 9.3.11 by SuperMonster003 on Jan 5, 2024.
public class MatCleaner implements ICleaner {

    private MatCleaner() {
        /* Empty body. */
    }

    public MatCleaner(Object object) {
        this();
    }

    @Override
    public void cleanup(long pointer) {
        try {
            Images.initOpenCvIfNeeded();
            Mat.n_release().invoke(null, pointer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
