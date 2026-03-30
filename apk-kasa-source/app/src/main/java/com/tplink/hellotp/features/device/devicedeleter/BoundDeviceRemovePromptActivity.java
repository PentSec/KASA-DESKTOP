package com.tplink.hellotp.features.device.devicedeleter;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BoundDeviceRemovePromptActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f14847f;

    private int oh() {
        if (getIntent() != null && getIntent().hasExtra("EXTRA_KEY_THEME")) {
            return getIntent().getIntExtra("EXTRA_KEY_THEME", 0);
        }
        return 0;
    }

    private void ph() {
        if (getIntent() != null) {
            i iVarU = i.u();
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (TextUtils.a(stringExtra)) {
                return;
            }
            this.f14847f = iVarU.c().z(stringExtra);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void qh() {
        /*
            r2 = this;
            r2.ph()
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            if (r0 == 0) goto L70
            java.lang.String r1 = "IOT.ROUTER"
            java.lang.String r0 = r0.getDeviceType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1c
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment.Ld(r0)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment.f14935s
            goto L72
        L1c:
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r1 = "IOT.IPCAMERA"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L33
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment.Ad(r0)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment.f14887r
            goto L72
        L33:
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r1 = "IOT.SMARTPLUGSWITCH"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L67
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r1 = "IOT.SMARTBULB"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L50
            goto L67
        L50:
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r1 = "IOT.HUB"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L70
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment.Ad(r0)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment.f14924r
            goto L72
        L67:
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f14847f
            com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment.ce(r0)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment.L
            goto L72
        L70:
            r0 = 0
            r1 = r0
        L72:
            if (r0 != 0) goto L75
            return
        L75:
            r2.L2(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity.qh():void");
    }

    private boolean rh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    public static void sh(Activity activity, DeviceContext deviceContext) {
        th(activity, deviceContext, 0);
    }

    public static void th(Activity activity, DeviceContext deviceContext, int i11) {
        Intent intent = new Intent(activity, (Class<?>) BoundDeviceRemovePromptActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (i11 != 0) {
            intent.putExtra("EXTRA_KEY_THEME", i11);
        }
        activity.startActivity(intent);
        activity.overridePendingTransition(u7.d.slide_in_from_bottom, u7.d.hold);
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(u7.i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (rh()) {
            return;
        }
        super.finish();
        overridePendingTransition(u7.d.hold, u7.d.slide_out_to_bottom);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int iOh = oh();
        if (iOh != 0) {
            setTheme(iOh);
        }
        setContentView(j.activity_base_layout);
        qh();
    }
}
