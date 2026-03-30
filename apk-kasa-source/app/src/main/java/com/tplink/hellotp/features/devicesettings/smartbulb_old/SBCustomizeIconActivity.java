package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SBCustomizeIconActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f17098f = new a();

    class a implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            SBCustomizeIconActivity.this.finish();
        }
    }

    @Nullable
    private DeviceContext oh() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_DEVICE_ID")) {
            return null;
        }
        String stringExtra = getIntent().getStringExtra("EXTRA_DEVICE_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return this.f10589a.c().z(stringExtra);
    }

    public static void ph(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) SBCustomizeIconActivity.class);
        intent.putExtra("EXTRA_DEVICE_ID", str);
        activity.startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        DeviceContext deviceContextOh = oh();
        if (deviceContextOh == null) {
            finish();
        }
        CustomizeIconFragment customizeIconFragmentVe = CustomizeIconFragment.Ve(deviceContextOh);
        customizeIconFragmentVe.qf(this.f17098f);
        getSupportFragmentManager().beginTransaction().add(u7.i.content, customizeIconFragmentVe).commit();
    }
}
