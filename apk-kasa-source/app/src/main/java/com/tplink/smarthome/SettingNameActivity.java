package com.tplink.smarthome;

import android.os.Bundle;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.DeviceSettingSetNameFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes6.dex */
public class SettingNameActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f71870f = SettingNameActivity.class.getSimpleName() + "TAG_DEVICE_SETTING_SET_NAME_FRAGMENT";

    private void initView() {
        DeviceContext deviceContextZ = this.f10589a.c().z(oh());
        if (deviceContextZ == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, DeviceSettingSetNameFragment.Wd(deviceContextZ), f71870f).commit();
    }

    private String oh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID") : "";
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        initView();
    }
}
