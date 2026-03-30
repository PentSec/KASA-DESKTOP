package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.triggersensor;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.smartdimmer.lightsensor.LightSensorFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.motionsensor.MotionSensorFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import pn.a;
import pn.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TriggerSensorManagerActivity extends TPActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f13595i = a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f13597g;

    private void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b("TriggerSensorManagerActivity", r.d(e11));
        }
    }

    private void oh() {
        if (getIntent() == null || getIntent().getExtras() == null) {
            return;
        }
        if (getIntent().getExtras().containsKey("KEY_EXTRA_FRAGMENT_CODE")) {
            this.f13596f = getIntent().getIntExtra("KEY_EXTRA_FRAGMENT_CODE", 0);
        }
        if (getIntent().getExtras().containsKey("KEY_EXTRA_DEVICE_ID")) {
            String stringExtra = getIntent().getStringExtra("KEY_EXTRA_DEVICE_ID");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.f13597g = this.f10589a.c().z(stringExtra);
        }
    }

    private void ph() {
        int i11 = this.f13596f;
        if (i11 == 16) {
            L2(MotionSensorFragment.Wd(this.f13597g, true), MotionSensorFragment.f17395q);
        } else if (i11 == 17) {
            L2(LightSensorFragment.Wd(this.f13597g, true), LightSensorFragment.f17334q);
        }
    }

    private boolean qh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return false;
        }
        return ((d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean rh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    public static void sh(Activity activity, int i11, String str) {
        Intent intent = new Intent(activity, (Class<?>) TriggerSensorManagerActivity.class);
        intent.putExtra("KEY_EXTRA_FRAGMENT_CODE", i11);
        intent.putExtra("KEY_EXTRA_DEVICE_ID", str);
        activity.startActivityForResult(intent, f13595i);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            return;
        }
        if (rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
        ph();
    }
}
