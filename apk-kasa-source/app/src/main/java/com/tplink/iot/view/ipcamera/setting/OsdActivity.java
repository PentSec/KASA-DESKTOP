package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityOsdNewIpcBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.OsdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class OsdActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityOsdNewIpcBinding f53561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OsdViewModel f53562b;

    private void kh() {
        this.f53562b.f60252r.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.x9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54816a.lh((Boolean) obj);
            }
        });
        this.f53562b.f60253s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.y9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54831a.mh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (bool.booleanValue()) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(String str, View view) {
        this.f53562b.L(false);
        uo.h.x(str, this.f53562b.f60242c.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(String str, View view) {
        this.f53562b.L(true);
        uo.h.w(str, this.f53562b.f60243d.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(String str, View view) {
        this.f53562b.M();
        uo.h.v(str, this.f53562b.f60246g.get());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        this.f53562b.N();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.cl_text) {
            return;
        }
        OSDTextSettingActivity.INSTANCE.a(this.f53562b.f60250p, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        final String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53561a = (ActivityOsdNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_osd_new_ipc);
        OsdViewModel osdViewModel = (OsdViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(OsdViewModel.class);
        this.f53562b = osdViewModel;
        this.f53561a.e(osdViewModel);
        this.f53561a.d(this);
        this.f53561a.f28614k.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.t9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54701a.nh(view);
            }
        });
        this.f53562b.J();
        this.f53561a.f28610e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.u9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54753a.oh(stringExtra, view);
            }
        });
        this.f53561a.f28612g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.v9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54769a.ph(stringExtra, view);
            }
        });
        this.f53561a.f28611f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.w9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54799a.qh(stringExtra, view);
            }
        });
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
