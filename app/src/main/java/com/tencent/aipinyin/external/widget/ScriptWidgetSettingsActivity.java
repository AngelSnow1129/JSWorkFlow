package com.tencent.aipinyin.external.widget;

import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.aipinyin.model.explorer.Explorer;
import com.tencent.aipinyin.model.explorer.ExplorerDirPage;
import com.tencent.aipinyin.model.explorer.ExplorerFileProvider;
import com.tencent.aipinyin.model.script.Scripts;
import com.tencent.aipinyin.ui.BaseActivity;
import com.tencent.aipinyin.ui.explorer.ExplorerView;
import com.tencent.aipinyin.util.ViewUtils;
import com.tencent.aipinyin.util.WorkingDirectoryUtils;
import com.tencent.aipinyin.R;
import com.tencent.aipinyin.databinding.ActivityScriptWidgetSettingsBinding;

/**
 * Created by Stardust on Jul 11, 2017.
 * Modified by SuperMonster003 as of May 8, 2023.
 */
public class ScriptWidgetSettingsActivity extends BaseActivity {

    private String mSelectedScriptFilePath;
    private Explorer mExplorer;
    private int mAppWidgetId;

    private ActivityScriptWidgetSettingsBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScriptWidgetSettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        mAppWidgetId = getIntent().getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID);
        setToolbarAsBack(R.string.text_please_choose_a_script);
        initScriptListRecyclerView();
    }

    private void setUpToolbarColors() {
        ViewUtils.setToolbarMenuIconsColorByThemeColorLuminance(this, binding.toolbar);
    }

    private void initScriptListRecyclerView() {
        mExplorer = new Explorer(new ExplorerFileProvider(Scripts.FILE_FILTER), 0);
        ExplorerView explorerView = binding.scriptList;
        String workingDirPath = WorkingDirectoryUtils.getPath();
        explorerView.setExplorer(mExplorer, ExplorerDirPage.createRoot(workingDirPath));
        explorerView.setOnItemClickListener((view, file) -> {
            mSelectedScriptFilePath = file.getPath();
            finish();
        });
        RecyclerView explorerItemListView = explorerView.getExplorerItemListView();
        if (explorerItemListView != null) {
            ViewUtils.excludePaddingClippableViewFromBottomNavigationBar(explorerItemListView);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_refresh) {
            mExplorer.refreshAll();
        } else if (item.getItemId() == R.id.action_clear_file_selection) {
            mSelectedScriptFilePath = null;
        }
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.script_widget_settings_menu, menu);
        setUpToolbarColors();
        return true;
    }

    @Override
    public void finish() {
        if (ScriptWidget.updateWidget(this, mAppWidgetId, mSelectedScriptFilePath)) {
            setResult(RESULT_OK, new Intent()
                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, mAppWidgetId));

        } else {
            setResult(RESULT_CANCELED, new Intent()
                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, mAppWidgetId));
        }
        super.finish();
    }

}
