package com.tplink.iot.view.deviceshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.iot.adapter.deviceshare.DeviceShareBlacklistAdapter;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceShareBlacklistActivity extends BaseActivity implements DeviceShareBlacklistAdapter.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f49849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f49850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceShareBlacklistAdapter f49851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<ShareBlacklistItemResult> f49852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceShareViewModel f49853e;

    class a implements Observer<List<ShareBlacklistItemResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ShareBlacklistItemResult> list) {
            DeviceShareBlacklistActivity.this.f49852d = list;
            DeviceShareBlacklistActivity.this.f49851c.p(DeviceShareBlacklistActivity.this.f49852d);
            if (DeviceShareBlacklistActivity.this.f49852d == null || DeviceShareBlacklistActivity.this.f49852d.isEmpty()) {
                DeviceShareBlacklistActivity.this.f49849a.setVisibility(0);
                DeviceShareBlacklistActivity.this.f49850b.setVisibility(8);
            } else {
                DeviceShareBlacklistActivity.this.f49849a.setVisibility(8);
                DeviceShareBlacklistActivity.this.f49850b.setVisibility(0);
            }
        }
    }

    class b implements Observer<n<Void>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 1) {
                return;
            }
            f0.A(DeviceShareBlacklistActivity.this, R.string.common_operation_failed);
        }
    }

    private void jh() {
        this.f49853e.Z().observe(this, new a());
        this.f49853e.X().observe(this, new b());
    }

    @Override // com.tplink.iot.adapter.deviceshare.DeviceShareBlacklistAdapter.c
    public void C8(ShareBlacklistItemResult shareBlacklistItemResult) {
        f0.w(this);
        this.f49853e.k0(shareBlacklistItemResult.getEmail());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_share_black_list);
        this.f49853e = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        setToolbarTitle(R.string.share_device_blacklist);
        this.f49849a = findViewById(R.id.ll_layout_empty);
        this.f49850b = (RecyclerView) findViewById(R.id.recycler_view_blacklist);
        DeviceShareBlacklistAdapter deviceShareBlacklistAdapter = new DeviceShareBlacklistAdapter(this, this.f49852d);
        this.f49851c = deviceShareBlacklistAdapter;
        deviceShareBlacklistAdapter.q(this);
        this.f49850b.setLayoutManager(new LinearLayoutManager(this));
        this.f49850b.setAdapter(this.f49851c);
        jh();
        this.f49853e.L();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_add) {
            startActivityForResult(new Intent(this, (Class<?>) DeviceShareBlacklistAddUserActivity.class), 3);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
