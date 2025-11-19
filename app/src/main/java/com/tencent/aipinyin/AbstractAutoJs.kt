package com.tencent.aipinyin

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.view.WindowManager
import com.benjaminwan.ocrlibrary.OcrEngine
import com.tencent.aipinyin.app.SimpleActivityLifecycleCallbacks
import com.tencent.aipinyin.core.accessibility.AccessibilityBridgeImpl
import com.tencent.aipinyin.core.accessibility.AccessibilityNotificationObserver
import com.tencent.aipinyin.core.accessibility.AccessibilityService
import com.tencent.aipinyin.core.accessibility.LayoutInspector
import com.tencent.aipinyin.core.activity.ActivityInfoProvider
import com.tencent.aipinyin.core.console.GlobalConsole
import com.tencent.aipinyin.core.pref.Pref.registerOnSharedPreferenceChangeListener
import com.tencent.aipinyin.core.record.accessibility.AccessibilityActionRecorder
import com.tencent.aipinyin.engine.LoopBasedJavaScriptEngine
import com.tencent.aipinyin.engine.RootAutomatorEngine
import com.tencent.aipinyin.engine.ScriptEngineManager
import com.tencent.aipinyin.engine.ScriptEngineService
import com.tencent.aipinyin.engine.ScriptEngineServiceBuilder
import com.tencent.aipinyin.inrt.autojs.LoopBasedJavaScriptEngineWithDecryption
import com.tencent.aipinyin.rhino.InterruptibleAndroidContextFactory
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.AppUtils
import com.tencent.aipinyin.runtime.api.ScreenMetrics
import com.tencent.aipinyin.runtime.api.Shell
import com.tencent.aipinyin.runtime.api.WrappedShizuku
import com.tencent.aipinyin.script.AutoFileSource
import com.tencent.aipinyin.script.JavaScriptSource
import com.tencent.aipinyin.theme.ThemeColorManager
import com.tencent.aipinyin.tool.UiHandler
import com.tencent.aipinyin.util.StringUtils
import com.tencent.aipinyin.util.ViewUtils
import com.tencent.aipinyin.BuildConfig
import com.tencent.aipinyin.R
import org.mozilla.javascript.ContextFactory
import java.io.File

/**
 * Created by Stardust on Nov 29, 2017.
 * Modified by SuperMonster003 as of Jun 10, 2022.
 * Transformed by SuperMonster003 on Oct 10, 2022.
 * Modified by LZX284 (https://github.com/LZX284) as of Sep 30, 2023.
 */
abstract class AbstractAutoJs protected constructor(val application: Application) {

    val applicationContext: Context = application.applicationContext
    val appUtils by lazy { createAppUtils(applicationContext) }
    val globalConsole by lazy { createGlobalConsole() }

    val rapidOcrEngine by lazy { OcrEngine(applicationContext) }

    val layoutInspector = LayoutInspector(applicationContext)
    val uiHandler = UiHandler(applicationContext)
    val infoProvider = ActivityInfoProvider(applicationContext)
    val scriptEngineService: ScriptEngineService = run {
        val scriptEngineManager = ScriptEngineManager(applicationContext)
        scriptEngineManager.registerEngine(JavaScriptSource.ENGINE) {
            val rt = createRuntime()
            when (isInrt) {
                true -> LoopBasedJavaScriptEngineWithDecryption(rt, applicationContext)
                else -> LoopBasedJavaScriptEngine(rt, applicationContext)
            }.also { it.runtime = rt }
        }
        initContextFactory()
        scriptEngineManager.registerEngine(AutoFileSource.ENGINE) { RootAutomatorEngine(applicationContext) }
        ScriptEngineServiceBuilder()
            .uiHandler(uiHandler)
            .globalConsole(globalConsole)
            .engineManger(scriptEngineManager)
            .build()
            .also { ScriptEngineService.setInstance(it) }
    }

    val notificationObserver = AccessibilityNotificationObserver(applicationContext)

    private val accessibilityActionRecorder = AccessibilityActionRecorder()

    init {
        addAccessibilityServiceDelegates()
        registerActivityLifecycleCallbacks()
        WrappedShizuku.onCreate()
        ThemeColorManager.init()
    }

    private fun initContextFactory() {
        ContextFactory.initGlobal(InterruptibleAndroidContextFactory(File(applicationContext.cacheDir, "classes")))
    }

    protected open fun createRuntime(): ScriptRuntime = ScriptRuntime.Builder()
        .setConsole(globalConsole)
        .setUiHandler(uiHandler)
        .setAccessibilityBridge(createAccessibilityBridge())
        .setAppUtils(appUtils)
        .setShellSupplier { Shell(applicationContext, true) }
        .build()

    fun createAccessibilityBridge() = AccessibilityBridgeImpl(this)

    private fun addAccessibilityServiceDelegates() {
        AccessibilityService.addDelegate(100, infoProvider)
        AccessibilityService.addDelegate(200, notificationObserver)
        AccessibilityService.addDelegate(300, accessibilityActionRecorder)
    }

    private fun registerActivityLifecycleCallbacks() {
        application.registerActivityLifecycleCallbacks(object : SimpleActivityLifecycleCallbacks() {

            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                ScreenMetrics.init(activity)
                appUtils.setCurrentActivity(activity)
                registerOnSharedPreferenceChangeListener { _, key ->
                    if (key == StringUtils.key(R.string.key_keep_screen_on_when_in_foreground)) {
                        configKeepScreenOnWhenInForeground(activity)
                    }
                }
            }

            override fun onActivityPaused(activity: Activity) = appUtils.setCurrentActivity(null)

            override fun onActivityResumed(activity: Activity) {
                configKeepScreenOnWhenInForeground(activity)
                appUtils.setCurrentActivity(activity)
            }

            private fun configKeepScreenOnWhenInForeground(activity: Activity) {
                if (ViewUtils.isKeepScreenOnWhenInForegroundAllPages) {
                    activity.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                } else {
                    activity.window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                }
            }
        })
    }

    open fun createAppUtils(context: Context) = AppUtils(context)

    open fun createGlobalConsole() = GlobalConsole(uiHandler)

    companion object {

        @JvmStatic
        @Suppress("KotlinConstantConditions")
        val isInrt get() = BuildConfig.isInrt

    }

}