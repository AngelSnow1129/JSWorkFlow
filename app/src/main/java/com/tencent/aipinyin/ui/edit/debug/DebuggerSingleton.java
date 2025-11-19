package com.tencent.aipinyin.ui.edit.debug;

import com.tencent.aipinyin.AutoJs;
import com.tencent.aipinyin.rhino.debug.Debugger;
import org.mozilla.javascript.ContextFactory;

public class DebuggerSingleton {

    private static final Debugger sDebugger = new Debugger(AutoJs.getInstance().getScriptEngineService(), ContextFactory.getGlobal());

    public static Debugger get(){
        return sDebugger;
    }

}
