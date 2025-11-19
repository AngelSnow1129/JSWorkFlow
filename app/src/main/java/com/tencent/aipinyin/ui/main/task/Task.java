package com.tencent.aipinyin.ui.main.task;

import android.content.Context;
import com.tencent.aipinyin.engine.ScriptEngine;
import com.tencent.aipinyin.execution.ScriptExecution;
import com.tencent.aipinyin.pio.PFiles;
import com.tencent.aipinyin.script.AutoFileSource;
import com.tencent.aipinyin.script.JavaScriptSource;
import com.tencent.aipinyin.script.ScriptSource;
import com.tencent.aipinyin.timing.IntentTask;
import com.tencent.aipinyin.timing.TimedTask;
import com.tencent.aipinyin.timing.TimedTaskManager;
import com.tencent.aipinyin.ui.timing.TimedTaskSettingActivity;
import com.tencent.aipinyin.util.WorkingDirectoryUtils;
import com.tencent.aipinyin.R;
import org.joda.time.format.DateTimeFormat;

import static com.tencent.aipinyin.util.FileUtils.TYPE.JAVASCRIPT;

/**
 * Created by Stardust on Nov 28, 2017.
 */
public abstract class Task {

    public abstract String getName();

    public abstract String getDesc();

    public abstract Context getContext();

    public abstract void cancel();

    public abstract String getEngineName();

    public static class PendingTask extends Task {

        private final Context mContext;
        private TimedTask mTimedTask;
        private IntentTask mIntentTask;

        public PendingTask(Context context, TimedTask timedTask) {
            mContext = context;
            mTimedTask = timedTask;
            mIntentTask = null;
        }

        public PendingTask(Context context, IntentTask intentTask) {
            mContext = context;
            mIntentTask = intentTask;
            mTimedTask = null;
        }

        public boolean taskEquals(Object task) {
            if (mTimedTask != null) {
                return mTimedTask.equals(task);
            }
            return mIntentTask.equals(task);
        }

        public TimedTask getTimedTask() {
            return mTimedTask;
        }

        @Override
        public String getName() {
            return PFiles.getElegantPath(getScriptPath(), WorkingDirectoryUtils.getPath(), true);
        }

        @Override
        public String getDesc() {
            if (mTimedTask != null) {
                long nextTime = mTimedTask.getNextTime(mContext);
                return mContext.getString(R.string.text_next_run_time) + ": " +
                        DateTimeFormat.forPattern("yyyy/MM/dd HH:mm").print(nextTime);
            } else {
                assert mIntentTask != null;
                Integer desc = TimedTaskSettingActivity.ACTION_DESC_MAP.get(mIntentTask.getAction());
                if (desc != null) {
                    return mContext.getString(desc);
                }
                return mIntentTask.getAction();
            }

        }

        @Override
        public Context getContext() {
            return mContext;
        }

        @Override
        public void cancel() {
            if (mTimedTask != null) {
                TimedTaskManager.removeTask(mTimedTask);
            } else {
                TimedTaskManager.removeTask(mIntentTask);
            }
        }

        private String getScriptPath() {
            if (mTimedTask != null) {
                return mTimedTask.getScriptPath();
            } else {
                assert mIntentTask != null;
                return mIntentTask.getScriptPath();
            }
        }

        @Override
        public String getEngineName() {
            if (getScriptPath().endsWith(JAVASCRIPT.extensionWithDot)) {
                return JavaScriptSource.ENGINE;
            } else {
                return AutoFileSource.ENGINE;
            }
        }

        public void setTimedTask(TimedTask timedTask) {
            mTimedTask = timedTask;
        }

        public void setIntentTask(IntentTask intentTask) {
            mIntentTask = intentTask;
        }

        public long getId() {
            if (mTimedTask != null)
                return mTimedTask.getId();
            return mIntentTask.getId();
        }
    }

    public static class RunningTask extends Task {
        private final ScriptExecution mScriptExecution;
        private final Context mContext;

        public RunningTask(Context context, ScriptExecution scriptExecution) {
            mScriptExecution = scriptExecution;
            mContext = context;
        }

        public ScriptExecution getScriptExecution() {
            return mScriptExecution;
        }

        @Override
        public String getName() {
            return mScriptExecution.getSource().getName();
        }

        @Override
        public String getDesc() {
            return mScriptExecution.getSource().getElegantPath();
        }

        @Override
        public Context getContext() {
            return mContext;
        }

        @Override
        public void cancel() {
            ScriptEngine<? extends ScriptSource> engine = mScriptExecution.getEngine();
            if (engine != null) {
                engine.forceStop();
            }
        }

        @Override
        public String getEngineName() {
            return mScriptExecution.getSource().getEngineName();
        }

    }

}
