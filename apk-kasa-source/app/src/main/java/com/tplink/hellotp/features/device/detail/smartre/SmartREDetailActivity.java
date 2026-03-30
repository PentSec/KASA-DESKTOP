package com.tplink.hellotp.features.device.detail.smartre;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.activity.TPActivity;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasaplug/REPlugDetail")
public class SmartREDetailActivity extends TPActivity {
    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).commit();
        }
    }

    private String oh() {
        if (getIntent() != null) {
            return getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        }
        return null;
    }

    private void ph() {
        L2(SmartREDetailFragment.Ze(oh()), SmartREDetailFragment.Z);
    }

    public static void qh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) SmartREDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        w00.a.i(this);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
    }
}
