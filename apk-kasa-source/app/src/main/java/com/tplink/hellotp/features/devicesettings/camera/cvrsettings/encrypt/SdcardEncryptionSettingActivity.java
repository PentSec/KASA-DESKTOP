package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.detail.base.NoMvpDetailActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SdcardEncryptionSettingActivity extends NoMvpDetailActivity {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f16307v = "SdcardEncryptionSettingActivity";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f16308w = SdcardEncryptionSettingActivity.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f16309x = pn.a.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16310r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DeviceContext f16311s;

    private void Ah() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f16310r);
        this.f16311s = deviceContextZ;
        if (deviceContextZ == null) {
            finish();
        }
        Bh(SdcardEncryptionSettingFragment.Sd(this.f16311s), "SdcardEncryptionSettingFragment");
    }

    private void Bh(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f16307v, r.d(e11));
        }
    }

    public static void Ch(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) SdcardEncryptionSettingActivity.class);
        intent.putExtra(f16308w, str);
        activity.startActivityForResult(intent, f16309x);
    }

    private void zh() {
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            String str = f16308w;
            if (extras.containsKey(str)) {
                this.f16310r = getIntent().getStringExtra(str);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(-1);
        finish();
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        zh();
        Ah();
    }
}
