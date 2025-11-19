package com.tencent.aipinyin.execution;

import com.tencent.aipinyin.AutoJs;
import com.tencent.aipinyin.core.pref.Language;
import com.tencent.aipinyin.engine.JavaScriptEngine;
import com.tencent.aipinyin.engine.ScriptEngine;
import com.tencent.aipinyin.runtime.ScriptRuntime;
import com.tencent.aipinyin.runtime.api.Console;
import com.tencent.aipinyin.runtime.api.augment.engines.Engines;
import com.tencent.aipinyin.script.ScriptSource;
import com.tencent.aipinyin.R;

import java.util.List;
import java.util.stream.Collectors;

import static com.tencent.aipinyin.util.StringUtils.str;

/**
 * Created by Stardust on May 3, 2017.
 * Modified by SuperMonster003 as of Jan 1, 2022.
 */
public class ScriptExecutionGlobalListener implements ScriptExecutionListener {

    private static final String ENGINE_TAG_START_TIME = "com.tencent.aipinyin.autojs.Goodbye, World";

    @Override
    public void onStart(ScriptExecution execution) {
        ScriptEngine<? extends ScriptSource> engine = execution.getEngine();

        emitEngineEvent("start", engine);

        engine.setTag(ENGINE_TAG_START_TIME, System.currentTimeMillis());
    }

    @Override
    public void onSuccess(ScriptExecution execution, Object result) {
        onFinish(execution);
    }

    private void onFinish(ScriptExecution execution) {
        ScriptEngine<? extends ScriptSource> engine = execution.getEngine();

        emitEngineEvent("finish", engine);
        emitEngineEvent("exit", engine);
        emitEngineEvent("stop", engine);

        Long startTime = (Long) engine.getTag(ENGINE_TAG_START_TIME);
        if (startTime != null) {
            printSeconds(execution, startTime);
        }
    }

    private void printSeconds(ScriptExecution execution, Long startTime) {
        double seconds = (System.currentTimeMillis() - startTime) / 1000.0;
        String secondsString = String.format(Language.getPrefLanguage().getLocale(), "%.3f", seconds).stripTrailing();
        Console console = AutoJs.getInstance().getScriptEngineService().getGlobalConsole();
        String path = execution.getSource().getElegantPath();
        console.verbose(str(R.string.text_execution_finished, path, secondsString));
    }

    @Override
    public void onException(ScriptExecution execution, Throwable e) {
        ScriptEngine<? extends ScriptSource> engine = execution.getEngine();

        emitEngineEvent("exception", engine, e);
        emitEngineEvent("error", engine, e);

        onFinish(execution);
    }

    private void emitEngineEvent(String eventName, ScriptEngine<? extends ScriptSource> engine, Object... args) {
        List<JavaScriptEngine> jsEngines = AutoJs.getInstance()
                .getScriptEngineService()
                .getEngines()
                .stream()
                .filter(JavaScriptEngine.class::isInstance)
                .map(JavaScriptEngine.class::cast)
                .collect(Collectors.toList());

        for (JavaScriptEngine jsEngine : jsEngines) {
            ScriptRuntime runtime = jsEngine.getRuntime();
            Engines.emit(runtime, eventName, engine, args);
        }
    }

}