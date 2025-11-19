package com.tencent.aipinyin.execution;

import com.tencent.aipinyin.AbstractAutoJs;
import com.tencent.aipinyin.core.looper.Loopers;
import com.tencent.aipinyin.engine.LoopBasedJavaScriptEngine;
import com.tencent.aipinyin.engine.ScriptEngine;
import com.tencent.aipinyin.engine.ScriptEngineManager;
import com.tencent.aipinyin.inrt.autojs.LoopBasedJavaScriptEngineWithDecryption;
import com.tencent.aipinyin.script.JavaScriptSource;
import com.tencent.aipinyin.script.ScriptSource;

/**
 * Created by Stardust on Oct 27, 2017.
 */
public class LoopedBasedJavaScriptExecution extends RunnableScriptExecution {

    public LoopedBasedJavaScriptExecution(ScriptEngineManager manager, ScriptExecutionTask task) {
        super(manager, task);
    }

    protected Object doExecution(ScriptEngine<? extends ScriptSource> engine) {
        engine.setTag(ScriptEngine.TAG_SOURCE, getSource());
        getListener().onStart(this);
        long delay = getConfig().getDelay();
        sleep(delay);
        long interval = getConfig().getInterval();

        var javaScriptEngine = AbstractAutoJs.isInrt()
                ? (LoopBasedJavaScriptEngineWithDecryption) engine
                : (LoopBasedJavaScriptEngine) engine;
        javaScriptEngine.getRuntime().loopers.setMainLooperQuitHandler(new Loopers.LooperQuitHandler() {
            long times = getConfig().getLoopTimes() == 0 ? Integer.MAX_VALUE : getConfig().getLoopTimes();

            @Override
            public boolean shouldQuit() {
                times--;
                if (times > 0) {
                    sleep(interval);
                    javaScriptEngine.execute(getSource());
                    return false;
                }
                javaScriptEngine.getRuntime().loopers.setMainLooperQuitHandler(null);
                return true;
            }
        });
        javaScriptEngine.execute(getSource());

        return null;
    }

    @Override
    public JavaScriptSource getSource() {
        return (JavaScriptSource) super.getSource();
    }

}
