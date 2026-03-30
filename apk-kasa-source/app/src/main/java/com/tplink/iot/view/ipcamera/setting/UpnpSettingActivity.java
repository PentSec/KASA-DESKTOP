package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityUpnpSettingBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.UpnpSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class UpnpSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UpnpSettingViewModel f53705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityUpnpSettingBinding f53706b;

    class a implements Observer<p20.a<String>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<String> aVar) {
            if (aVar == null || aVar.b()) {
                return;
            }
            String strA = aVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            com.tplink.libbaseui.base.utils.f0.C(UpnpSettingActivity.this, strA);
        }
    }

    private void fh() {
        setToolbarTitle(R.string.upnp);
        this.f53706b.f30430a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.yb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54833a.gh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        if (this.f53705a.f60337a.get()) {
            this.f53705a.z(false);
        } else {
            this.f53705a.z(true);
        }
    }

    private void hh() {
        this.f53705a.f60340d.observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f53705a = (UpnpSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(UpnpSettingViewModel.class);
        ActivityUpnpSettingBinding activityUpnpSettingBinding = (ActivityUpnpSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_upnp_setting);
        this.f53706b = activityUpnpSettingBinding;
        activityUpnpSettingBinding.d(this.f53705a);
        fh();
        hh();
    }
}
