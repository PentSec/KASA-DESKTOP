package com.tplink.iot.view.ipcamera.memories;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.view.ipcamera.memories.MemoriesFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import uo.q;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/play/MemoriesActivity")
public class MemoriesActivity extends BaseActivity implements MemoriesFragment.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Toolbar f51739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MenuItem f51740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f51741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentManager f51742d;

    private boolean fh() {
        MemoriesFragment memoriesFragment = (MemoriesFragment) this.f51742d.findFragmentByTag("Main.MemoriesFragment");
        if (memoriesFragment != null) {
            return memoriesFragment.Wd();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        onBackPressed();
    }

    private void hh() {
        MemoriesFragment memoriesFragment = (MemoriesFragment) this.f51742d.findFragmentByTag("Main.MemoriesFragment");
        if (memoriesFragment != null) {
            memoriesFragment.Ad();
        }
    }

    private void ih() {
        MemoriesFragment memoriesFragment = (MemoriesFragment) this.f51742d.findFragmentByTag("Main.MemoriesFragment");
        if (memoriesFragment != null) {
            memoriesFragment.Cd();
        }
        q.e();
    }

    private void initData() {
        this.f51742d = getSupportFragmentManager();
    }

    private void initView() {
        setContentView(R.layout.activity_memories);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f51739a = toolbar;
        toolbar.setContentInsetStartWithNavigation(0);
        this.f51739a.setTitle(R.string.memories_title);
        setSupportActionBar(this.f51739a);
        this.f51739a.setNavigationOnClickListener(new View.OnClickListener() { // from class: xv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92907a.gh(view);
            }
        });
    }

    private void jh() {
        FragmentTransaction fragmentTransactionBeginTransaction = this.f51742d.beginTransaction();
        MemoriesFragment memoriesFragment = new MemoriesFragment();
        fragmentTransactionBeginTransaction.add(R.id.main_fragment_container, memoriesFragment, "Main.MemoriesFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", getIntent().getStringExtra("device_id_md5"));
        memoriesFragment.setArguments(bundle);
        memoriesFragment.De(this);
        memoriesFragment.le();
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void M(int i11) {
        if (i11 <= 1) {
            this.f51739a.setTitle(getString(R.string.memory_filter_select, "" + i11));
        } else {
            this.f51739a.setTitle(getString(R.string.memory_filter_selects, "" + i11));
        }
        this.f51739a.setNavigationIcon(R.mipmap.close);
        MenuItem menuItem = this.f51740b;
        if (menuItem != null) {
            menuItem.setIcon(fh() ? R.mipmap.memory_edit_selected : R.mipmap.memory_edit_unselected);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MemoriesFragment memoriesFragment = (MemoriesFragment) this.f51742d.findFragmentByTag("Main.MemoriesFragment");
        if (memoriesFragment == null || !memoriesFragment.Sd()) {
            super.onBackPressed();
        } else {
            memoriesFragment.sd();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.menu_memory_filter, menu);
        this.f51740b = menu.findItem(R.id.memories_edit);
        this.f51741c = menu.findItem(R.id.memories_filter);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (R.id.memories_filter == itemId) {
            ih();
            return false;
        }
        if (R.id.memories_edit == itemId) {
            hh();
        } else if (16908332 == itemId) {
            onBackPressed();
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void pd() {
        this.f51739a.setTitle(R.string.memories_title);
        this.f51739a.setNavigationIcon(2131231869);
        MenuItem menuItem = this.f51740b;
        if (menuItem != null) {
            menuItem.setIcon(R.mipmap.memory_edit);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.memories.MemoriesFragment.c
    public void v4(boolean z11) {
        MenuItem menuItem = this.f51741c;
        if (menuItem != null) {
            menuItem.setIcon(z11 ? R.mipmap.nav_blue_filter : R.mipmap.memory_filter);
        }
    }
}
