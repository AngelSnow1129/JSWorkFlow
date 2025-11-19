package com.tencent.aipinyin.core.broadcast;

import com.tencent.aipinyin.core.eventloop.EventEmitter;
import com.tencent.aipinyin.core.looper.Timer;
import com.tencent.aipinyin.runtime.ScriptBridges;

/**
 * Created by Stardust on Apr 1, 2018.
 */
public class BroadcastEmitter extends EventEmitter {

    public BroadcastEmitter(ScriptBridges bridges, Timer timer) {
        super(bridges, timer);
        Broadcast.registerListener(this);
    }

    public boolean onBroadcast(String eventName, Object... args) {
        return super.emit(eventName, args);
    }

    public void unregister() {
        Broadcast.unregisterListener(this);
    }

    @Override
    public boolean emit(String eventName, Object... args) {
        Broadcast.send(eventName, args);
        return true;
    }
}
