package com.tplink.hellotp.features.device.notification.base;

import aa.b;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import ce.a;
import com.tplink.hellotp.activity.TPActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.model.NotificationSetting;
import on.c;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceNotificationSettingActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f15378f;

    @Nullable
    private DeviceContext oh() {
        if (getIntent() == null) {
            return null;
        }
        return rh(getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID"));
    }

    @Nullable
    private NotificationSetting ph() {
        if (getIntent() == null) {
            return null;
        }
        return ((b) this.f10589a.o().getSettings()).l(getIntent().getStringExtra("EXTRA_KEY_NOTIFICATION_SETTING_ID"));
    }

    private void qh() {
        this.f15378f.i();
        NotificationSetting notificationSettingPh = ph();
        DeviceContext deviceContextOh = oh();
        if (deviceContextOh == null) {
            deviceContextOh = rh(be.b.s(notificationSettingPh));
        }
        if (deviceContextOh == null) {
            return;
        }
        Bundle bundleA = a.a(deviceContextOh, notificationSettingPh);
        bundleA.putBoolean("EXTRA_SHOW_DEVICE_NAME", true);
        Fragment fragmentD = a.d(deviceContextOh, bundleA);
        if (fragmentD == null) {
            return;
        }
        this.f15378f.o(fragmentD, ce.b.I2);
    }

    @Nullable
    private DeviceContext rh(String str) {
        return this.f10589a.c().z(str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f15378f.l(ce.b.I2)) {
            return;
        }
        this.f15378f.n();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15378f = new c(this, ce.b.I2);
        setContentView(j.activity_base_layout);
        qh();
    }
}
