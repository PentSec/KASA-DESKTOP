package com.tplink.iot.view.iotcommon;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iot.IoTSettingAvatarAdapter;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingAvatarViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingAvatarActivity extends BaseActivity implements IoTSettingAvatarAdapter.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTSettingAvatarViewModel f50991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ot.a> f50992b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IoTSettingAvatarAdapter f50993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MenuItem f50995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50996f;

    private void eh() {
        setToolbarTitle(R.string.select_device_icon);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.f50994d = this.f50991a.p();
        boolean z11 = false;
        for (String str : this.f50991a.q()) {
            ot.a aVar = new ot.a(str, false);
            if (!TextUtils.isEmpty(this.f50994d) && this.f50994d.equals(str)) {
                aVar.c(true);
                z11 = true;
            }
            this.f50992b.add(aVar);
        }
        if (!z11) {
            this.f50992b.get(0).c(true);
        }
        IoTSettingAvatarAdapter ioTSettingAvatarAdapter = new IoTSettingAvatarAdapter(this.f50992b, this.f50991a.s(), this.f50991a.r(), this.f50991a.v());
        this.f50993c = ioTSettingAvatarAdapter;
        ioTSettingAvatarAdapter.v(this);
        recyclerView.setAdapter(this.f50993c);
    }

    private boolean fh() {
        return TextUtils.isEmpty(this.f50994d) || !this.f50994d.equals(this.f50993c.r());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_setting_avatar);
        this.f50996f = getIntent().getStringExtra("device_id_md5");
        this.f50991a = (IoTSettingAvatarViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f50996f)).get(IoTSettingAvatarViewModel.class);
        eh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f50995e = menuItemFindItem;
        menuItemFindItem.setEnabled(fh());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f50991a.z(this.f50993c.r());
        uo.i.f(this.f50996f, this.f50993c.r());
        finish();
        return true;
    }

    @Override // com.tplink.iot.adapter.iot.IoTSettingAvatarAdapter.d
    public void x(int i11) {
        this.f50995e.setEnabled(fh());
    }
}
