package com.tplink.iot.kasadevicescommon.iotcommon.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevicescommon.iotcommon.adapter.KasaIoTSettingAvatarAdapter;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingAvatarViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTSettingAvatarActivity extends BaseActivity implements KasaIoTSettingAvatarAdapter.d, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IoTSettingAvatarViewModel f45428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ot.a> f45429b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaIoTSettingAvatarAdapter f45430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f45431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f45433f;

    private void eh() {
        View viewFindViewById = findViewById(R.id.btn_save);
        this.f45431d = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ((TextViewPlus) findViewById(R.id.portrait_desc)).setText(getString(R.string.customize_icon_message, this.f45428a.t().getDisplayString(this)));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        this.f45432e = this.f45428a.p();
        boolean z11 = false;
        for (String str : this.f45428a.q()) {
            ot.a aVar = new ot.a(str, false);
            if (!TextUtils.isEmpty(this.f45432e) && this.f45432e.equals(str)) {
                aVar.c(true);
                z11 = true;
            }
            this.f45429b.add(aVar);
        }
        if (!z11) {
            this.f45429b.get(0).c(true);
        }
        KasaIoTSettingAvatarAdapter kasaIoTSettingAvatarAdapter = new KasaIoTSettingAvatarAdapter(this.f45429b, this.f45428a.s(), this.f45428a.r(), this.f45428a.v());
        this.f45430c = kasaIoTSettingAvatarAdapter;
        kasaIoTSettingAvatarAdapter.u(this);
        recyclerView.setAdapter(this.f45430c);
        this.f45431d.setEnabled(true ^ z11);
    }

    private boolean fh() {
        return TextUtils.isEmpty(this.f45432e) || !this.f45432e.equals(this.f45430c.q());
    }

    private void gh() {
        this.f45428a.z(this.f45430c.q());
        uo.i.f(this.f45433f, this.f45430c.q());
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_save) {
            gh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_iot_setting_avatar);
        this.f45433f = getIntent().getStringExtra("device_id_md5");
        this.f45428a = (IoTSettingAvatarViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f45433f)).get(IoTSettingAvatarViewModel.class);
        eh();
    }

    @Override // com.tplink.iot.kasadevicescommon.iotcommon.adapter.KasaIoTSettingAvatarAdapter.d
    public void x(int i11) {
        this.f45431d.setEnabled(fh());
    }
}
