package com.tplink.hellotp.features.device.detail.common.preset_old;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.light.preset_old.LightPresetSelectionFragment;
import com.tplinkra.iot.devices.DeviceContext;
import pn.b;
import pn.c;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class PresetSelectionActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f13495g = PresetSelectionActivity.class.getSimpleName() + "_EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f13496f;

    private void oh() {
        if (getIntent() != null) {
            Intent intent = getIntent();
            String str = f13495g;
            if (intent.hasExtra(str)) {
                this.f13496f = this.f10589a.c().z(getIntent().getStringExtra(str));
            }
        }
    }

    public static void ph(Activity activity, DeviceContext deviceContext) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) PresetSelectionActivity.class);
        intent.putExtra(f13495g, deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        b.u().v(new c(i11, i12, intent));
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oh();
        setContentView(j.activity_base_layout);
        Fragment fragmentB = a.b(this.f13496f);
        if (fragmentB != null) {
            getSupportFragmentManager().beginTransaction().add(i.content, fragmentB, LightPresetSelectionFragment.f14365w).commit();
        }
    }
}
