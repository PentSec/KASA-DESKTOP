package com.tplink.hellotp.features.device.detail.zdevice;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.detail.zdevice.lock.LockDetailFragment;
import com.tplink.hellotp.features.device.detail.zdevice.sensor.SensorDetailFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ZDeviceDetailActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f14647g = ZDeviceDetailActivity.class.getSimpleName() + "EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f14648f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14649a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f14649a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14649a[DeviceCategory.DEVICE_ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14649a[DeviceCategory.DEVICE_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14649a[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14649a[DeviceCategory.DEVICE_LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).commit();
        }
    }

    private String oh() {
        return getIntent() != null ? getIntent().getStringExtra(f14647g) : "";
    }

    @Nullable
    private AbstractZDeviceDetailFragment ph(DeviceContext deviceContext) {
        int i11 = a.f14649a[deviceContext.getDeviceCategory().ordinal()];
        if (i11 == 1) {
            return SensorDetailFragment.je(deviceContext.getDeviceId());
        }
        if (i11 == 2 || i11 == 3 || i11 == 4) {
            return SensorDetailFragment.je(deviceContext.getDeviceId());
        }
        if (i11 != 5) {
            return null;
        }
        return LockDetailFragment.pe(deviceContext.getDeviceId());
    }

    private void qh() {
        this.f14648f = oh();
    }

    private void rh() {
        AbstractZDeviceDetailFragment abstractZDeviceDetailFragmentPh = ph(this.f10589a.c().z(this.f14648f));
        if (abstractZDeviceDetailFragmentPh != null) {
            L2(abstractZDeviceDetailFragmentPh, AbstractZDeviceDetailFragment.f14635w);
        }
    }

    public static void sh(Context context, String str) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ZDeviceDetailActivity.class);
        intent.putExtra(f14647g, str);
        context.startActivity(intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
        if (TextUtils.isEmpty(this.f14648f)) {
            return;
        }
        rh();
    }
}
