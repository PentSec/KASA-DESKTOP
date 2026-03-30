package com.tplink.hellotp.features.device.detail.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDelegate;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasaplug/plugDetail")
public class DeviceDetailActivity extends NoMvpDetailActivity {
    private void Ah() {
        int iZh = zh();
        if (iZh != 0) {
            setTheme(iZh);
        }
    }

    public static void Bh(Activity activity, DeviceContext deviceContext) {
        Ch(activity, deviceContext, 0);
    }

    public static void Ch(Activity activity, DeviceContext deviceContext, int i11) {
        Intent intent = new Intent(activity, (Class<?>) DeviceDetailActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (i11 != 0) {
            intent.putExtra("EXTRA_KEY_THEME", i11);
        }
        activity.startActivity(intent);
    }

    private int zh() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_KEY_THEME")) {
            return 0;
        }
        return getIntent().getIntExtra("EXTRA_KEY_THEME", 0);
    }

    @Override // com.tplink.hellotp.features.device.detail.base.AbstractDetailActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        Ah();
        setContentView(j.activity_base_layout);
        vh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(false);
        super.onDestroy();
    }
}
