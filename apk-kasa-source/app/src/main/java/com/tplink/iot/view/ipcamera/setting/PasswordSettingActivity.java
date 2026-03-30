package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class PasswordSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PasswordSettingViewModel f53563a;

    public PasswordSettingViewModel eh() {
        return this.f53563a;
    }

    public void fh(int i11) {
        getSupportFragmentManager().beginTransaction().replace(R.id.content, i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? null : new DeviceResetFragment() : new CloudPasswordCheckFragment() : new DevicePasswordCheckFragment() : new DevicePasswordSettingFragment(), "f1").commit();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        setContentView(R.layout.activity_blank);
        PasswordSettingViewModel passwordSettingViewModel = (PasswordSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(PasswordSettingViewModel.class);
        this.f53563a = passwordSettingViewModel;
        passwordSettingViewModel.t();
        fh(this.f53563a.u() ? 1 : 0);
    }
}
