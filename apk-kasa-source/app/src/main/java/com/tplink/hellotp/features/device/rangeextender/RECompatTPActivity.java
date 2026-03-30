package com.tplink.hellotp.features.device.rangeextender;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.e;
import com.tplink.hellotp.activity.EnterPasswordActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.RangeExtender;
import com.tplink.hellotp.shared.ConnectionStatusEnum;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RECompatTPActivity extends TPActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f15468f = "RECompatTPActivity";

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15469a;

        static {
            int[] iArr = new int[ConnectionStatusEnum.values().length];
            f15469a = iArr;
            try {
                iArr[ConnectionStatusEnum.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15469a[ConnectionStatusEnum.UNAVAILABLE_CLOUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15469a[ConnectionStatusEnum.UNAVAILABLE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15469a[ConnectionStatusEnum.UNAVAILABLE_SOAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15469a[ConnectionStatusEnum.AUTHENTICATION_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void oh() {
        Intent intent = getIntent();
        if (TextUtils.isEmpty(intent.getStringExtra("EXTRA_KEY_DEVICE_ID"))) {
            return;
        }
        String stringExtra = intent.getStringExtra("EXTRA_KEY_DEVICE_ID");
        DeviceContext deviceContextZ = this.f10589a.c().z(stringExtra);
        this.f10589a.l().setDeviceIndex(stringExtra);
        if (deviceContextZ == null || TextUtils.isEmpty(deviceContextZ.getIPAddress())) {
            return;
        }
        this.f10589a.l().setHost(deviceContextZ.getIPAddress());
    }

    private void ph(Bundle bundle) {
        DeviceContext deviceContextD;
        if (bundle != null && bundle.containsKey("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG") && bundle.getSerializable("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG") != null && c.i().b() == null) {
            SmartDevice smartDevice = (SmartDevice) bundle.getSerializable("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG");
            if (smartDevice == null && (deviceContextD = zd0.a.t(this.f10589a).D()) != null) {
                smartDevice = SmartDevice.getSmartDevice(deviceContextD);
            }
            c.i().l(smartDevice);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ph(bundle);
        oh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity
    public void onEventMainThread(e eVar) {
        r.e(f15468f, "ConnectionStatusEvent: " + eVar.f2087a);
        SmartDevice smartDeviceB = c.i().b();
        zd0.a aVarT = zd0.a.t(this.f10589a);
        if (smartDeviceB != null && aVarT.q() && smartDeviceB.hasMaxConnectionUnavailableCount() && !c.i().j()) {
            kh(getString(p.unable_to_connect_to_server_title), getString(p.error_no_internet_connection_1_5_and_5_1_obc1b));
            return;
        }
        int i11 = a.f15469a[eVar.f2087a.ordinal()];
        if (i11 == 1) {
            if (smartDeviceB != null) {
                smartDeviceB.resetConnectionUnavailableCount();
            }
            this.f10589a.l().W0();
            return;
        }
        if (i11 == 2) {
            if (smartDeviceB == null || !aVarT.q()) {
                return;
            }
            if (smartDeviceB.hasMaxConnectionUnavailableCount()) {
                smartDeviceB.setCloudOnline(false);
                if (!smartDeviceB.isLocalOnline() && zd0.a.t(this.f10589a).q()) {
                    kh(getString(p.unable_to_connect_to_server_title), getString(p.error_server_connection_failed));
                    return;
                }
            }
            smartDeviceB.addConnectionUnavailableCount();
            c.i().l(smartDeviceB);
            return;
        }
        if (i11 == 3) {
            if (smartDeviceB != null && aVarT.q() && td0.c.s(smartDeviceB.getMac()).equalsIgnoreCase(eVar.b())) {
                if (smartDeviceB.hasMaxConnectionUnavailableCount()) {
                    smartDeviceB.setLocalOnline(false);
                    if (!smartDeviceB.isCloudOnline() && zd0.a.t(this.f10589a).q()) {
                        kh(getString(p.alert_device_unreachable_title), getString(p.alert_device_unreachable_message));
                        return;
                    }
                }
                smartDeviceB.addConnectionUnavailableCount();
                c.i().l(smartDeviceB);
                return;
            }
            return;
        }
        if (i11 == 4) {
            this.f10589a.l().a();
            if (this.f10589a.l().R()) {
                kh(getString(p.alert_device_unreachable_title), getString(p.alert_device_unreachable_message));
                return;
            }
            return;
        }
        if (i11 != 5) {
            super.onEventMainThread(eVar);
            return;
        }
        if (!TextUtils.isEmpty(this.f10589a.l().getDeviceIndex())) {
            ((RangeExtender) this.f10589a.c().z(this.f10589a.l().getDeviceIndex())).password = "";
        }
        startActivity(new Intent(this, (Class<?>) EnterPasswordActivity.class));
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        qh(bundle);
    }

    protected void qh(Bundle bundle) {
        if (c.i().b() != null) {
            SmartDevice smartDeviceB = c.i().b();
            if (TextUtils.isEmpty(smartDeviceB.getType())) {
                bundle.putSerializable("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG", null);
            } else {
                bundle.putSerializable("TPActivity.TAG_SHOW_CONNECTION_ERROR_DIALOG", smartDeviceB);
            }
        }
    }
}
