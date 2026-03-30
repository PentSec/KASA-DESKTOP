package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.DeviceSettingSetNameFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.Stack;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SBDeviceSettingActivity extends TPActivity implements ve.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f17110f;

    private DeviceSettingSetNameFragment oh() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) td0.c.h(this.f10589a.c(), this.f17110f);
        deviceContextImpl.setDeviceType("IOT.SMARTBULB");
        return DeviceSettingSetNameFragment.Wd(deviceContextImpl);
    }

    private String ph() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID") : "";
    }

    public static Intent qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SBDeviceSettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", str);
        return intent;
    }

    private void rh() {
        String strPh = ph();
        this.f17110f = strPh;
        SBDeviceSettingFragment sBDeviceSettingFragmentCd = SBDeviceSettingFragment.Cd(strPh);
        this.f10592d.push(new TPActivity.e("SBPowerUsageActivity.TAG_DEVICE_SETTINGS_FRAGMENT", null));
        getSupportFragmentManager().beginTransaction().add(u7.i.content, sBDeviceSettingFragmentCd, "SBPowerUsageActivity.TAG_DEVICE_SETTINGS_FRAGMENT").commit();
    }

    @Override // ve.a
    public void jf(Fragment fragment, String str) {
        ih(fragment, str, null);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("SBDeviceSettingActivity", "onBackPressed");
        if (this.f10592d.size() <= 1) {
            finish();
            return;
        }
        if (this.f10592d.isEmpty()) {
            return;
        }
        Log.i("SBDeviceSettingActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        sh(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Log.d("SBDeviceSettingActivity", "on Create");
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        rh();
    }

    public void sh(String str, Bundle bundle) {
        r.e("SBDeviceSettingActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("SBPowerUsageActivity.TAG_DEVICE_SETTINGS_FRAGMENT") ? SBDeviceSettingFragment.Cd(this.f17110f) : str.equals("SBPowerUsageActivity.TAG_SET_NAME_FRAGMENT") ? oh() : null, str, bundle);
    }
}
