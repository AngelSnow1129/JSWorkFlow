package com.tencent.aipinyin.inrt.launch

import android.annotation.SuppressLint
import com.tencent.aipinyin.app.GlobalAppContext

/**
 * Created by Stardust on Mar 21, 2018.
 */
@SuppressLint("StaticFieldLeak")
object GlobalProjectLauncher: AssetsProjectLauncher("project", GlobalAppContext.get())
