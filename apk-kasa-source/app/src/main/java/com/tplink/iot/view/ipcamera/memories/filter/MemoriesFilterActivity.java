package com.tplink.iot.view.ipcamera.memories.filter;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.databinding.ActivityMemoriesFilterBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesFilterViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;
import vv.f;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesFilterActivity extends BaseActivity implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f51865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityMemoriesFilterBinding f51866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MemoriesFilterAdapter f51867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MemoriesFilterBean f51868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MemoriesFilterBean f51869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MemoriesFilterViewModel f51870f;

    class a implements Observer<List<y70.a>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<y70.a> list) {
            if (list == null || list.isEmpty()) {
                MemoriesFilterActivity.this.f51870f.f58915k.set(false);
                return;
            }
            MemoriesFilterActivity.this.f51870f.f58915k.set(true);
            MemoriesFilterActivity.this.f51867c.q(new ArrayList(list));
            MemoriesFilterActivity.this.f51867c.p(MemoriesFilterActivity.this.f51868d.getOnlyDeviceName());
        }
    }

    private void initData() {
        MemoriesFilterBean memoriesFilterBean = (MemoriesFilterBean) getIntent().getSerializableExtra("memories_filter_bean");
        if (memoriesFilterBean == null) {
            this.f51868d = new MemoriesFilterBean();
        } else {
            this.f51868d = memoriesFilterBean.m89clone();
        }
        MemoriesFilterBean memoriesFilterBeanM89clone = this.f51868d.m89clone();
        this.f51869e = memoriesFilterBeanM89clone;
        if (memoriesFilterBeanM89clone.getDesignatedDeviceidMD5() == null) {
            this.f51870f.f58915k.set(true);
        } else {
            this.f51870f.f58915k.set(false);
        }
        this.f51867c = new MemoriesFilterAdapter();
        this.f51866b.f28230k.setLayoutManager(new LinearLayoutManager(this));
        this.f51866b.f28230k.setAdapter(this.f51867c);
        this.f51870f.f58909c.set(this.f51868d.isHasPicture());
        this.f51870f.f58910d.set(this.f51868d.isHasVideo());
        this.f51870f.f58911e.set(this.f51868d.isHasCloudVideo());
        this.f51870f.f58912f.set(this.f51868d.isHasSummaryVideo());
        this.f51870f.f58913g.set(this.f51868d.isOnlyLike());
        this.f51870f.f58914i.set(this.f51868d.isOnlyUnLick());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean kh(MenuItem menuItem) {
        this.f51868d = this.f51869e.m89clone();
        this.f51867c.n();
        this.f51870f.f58909c.set(false);
        this.f51870f.f58910d.set(false);
        this.f51870f.f58911e.set(false);
        this.f51870f.f58912f.set(false);
        this.f51870f.f58913g.set(false);
        this.f51870f.f58914i.set(false);
        return false;
    }

    private void lh() {
        this.f51870f.p().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_bottom /* 2131362385 */:
                Intent intent = new Intent();
                this.f51868d.setHasPicture(this.f51870f.f58909c.get());
                this.f51868d.setHasVideo(this.f51870f.f58910d.get());
                this.f51868d.setHasCloudVideo(this.f51870f.f58911e.get());
                this.f51868d.setHasSummaryVideo(this.f51870f.f58912f.get());
                this.f51868d.setOnlyLike(this.f51870f.f58913g.get());
                this.f51868d.setOnlyUnLick(this.f51870f.f58914i.get());
                MemoriesFilterAdapter memoriesFilterAdapter = this.f51867c;
                if (memoriesFilterAdapter != null) {
                    this.f51868d.setOnlyDeviceName(memoriesFilterAdapter.o());
                }
                intent.putExtra("memories_filter_bean", this.f51868d);
                setResult(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, intent);
                finish();
                break;
            case R.id.cloud_video_item /* 2131363139 */:
                this.f51870f.f58911e.set(!r3.get());
                break;
            case R.id.favorite_item /* 2131364039 */:
                this.f51870f.f58913g.set(!r3.get());
                break;
            case R.id.image_item /* 2131364515 */:
                this.f51870f.f58909c.set(!r3.get());
                break;
            case R.id.summary_video_item /* 2131368315 */:
                this.f51870f.f58912f.set(!r3.get());
                break;
            case R.id.unfavorite_item /* 2131370309 */:
                this.f51870f.f58914i.set(!r3.get());
                break;
            case R.id.video_item /* 2131370383 */:
                this.f51870f.f58910d.set(!r3.get());
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f51866b = (ActivityMemoriesFilterBinding) DataBindingUtil.setContentView(this, R.layout.activity_memories_filter);
        this.f51870f = (MemoriesFilterViewModel) ViewModelProviders.of(this).get(MemoriesFilterViewModel.class);
        this.f51866b.e(this);
        this.f51866b.d(this.f51870f);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f51865a = toolbar;
        toolbar.setTitle(R.string.memory_filter);
        setSupportActionBar(this.f51865a);
        this.f51865a.setNavigationOnClickListener(new View.OnClickListener() { // from class: yv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f93483a.jh(view);
            }
        });
        this.f51865a.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: yv.b
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f93484a.kh(menuItem);
            }
        });
        initData();
        lh();
        if (this.f51869e.getDesignatedDeviceidMD5() == null) {
            this.f51870f.q();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.memu_memory_reset_filter, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.memories_reset_filter != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f51868d = this.f51869e.m89clone();
        this.f51867c.n();
        this.f51870f.f58909c.set(false);
        this.f51870f.f58910d.set(false);
        this.f51870f.f58911e.set(false);
        this.f51870f.f58912f.set(false);
        this.f51870f.f58913g.set(false);
        this.f51870f.f58914i.set(false);
        return false;
    }
}
