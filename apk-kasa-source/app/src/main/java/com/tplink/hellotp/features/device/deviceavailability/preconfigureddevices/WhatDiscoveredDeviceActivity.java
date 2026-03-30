package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WhatDiscoveredDeviceActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14811f = "WhatDiscoveredDeviceActivity";

    public static void oh(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) WhatDiscoveredDeviceActivity.class));
    }

    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            Log.e(f14811f, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        L2(new WhatDiscoveredDeviceFragment(), WhatDiscoveredDeviceFragment.f14812g);
    }
}
