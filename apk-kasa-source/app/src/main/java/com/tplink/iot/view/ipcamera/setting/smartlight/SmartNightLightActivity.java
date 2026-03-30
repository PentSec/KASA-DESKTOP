package com.tplink.iot.view.ipcamera.setting.smartlight;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivitySmartLightOptionBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.smartlight.SmartNightLightViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import org.apache.commons.lang.b;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class SmartNightLightActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivitySmartLightOptionBinding f54689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartNightLightViewModel f54690b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(Boolean bool) {
        this.f54690b.f61488a.set(b.d(bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            f0.C(this, str);
        }
    }

    public static void ih(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SmartNightLightActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void jh() {
        this.f54690b.u().observe(this, new Observer() { // from class: lw.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f82151a.gh((Boolean) obj);
            }
        });
        this.f54690b.f61490c.observe(this, new Observer() { // from class: lw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f82152a.hh((p20.a) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.smart_light_switch) {
            return;
        }
        this.f54690b.E();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f54689a = (ActivitySmartLightOptionBinding) DataBindingUtil.setContentView(this, R.layout.activity_smart_light_option);
        SmartNightLightViewModel smartNightLightViewModel = (SmartNightLightViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getIntent().getStringExtra("device_id_md5"))).get(SmartNightLightViewModel.class);
        this.f54690b = smartNightLightViewModel;
        this.f54689a.e(smartNightLightViewModel);
        this.f54689a.d(this);
        setToolbarTitle(getString(R.string.smart_dark_light_title));
        jh();
    }
}
