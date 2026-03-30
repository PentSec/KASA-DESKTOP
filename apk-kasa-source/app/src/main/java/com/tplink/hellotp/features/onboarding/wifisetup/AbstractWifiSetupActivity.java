package com.tplink.hellotp.features.onboarding.wifisetup;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.wifisetup.a;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequestSendHelper;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import x7.f;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractWifiSetupActivity<V, P extends com.tplink.hellotp.features.onboarding.wifisetup.a<V>> extends AbstractMvpActivity<V, P> implements c, f, yk.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19740q = "AbstractWifiSetupActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f19741r = AbstractWifiSetupActivity.class.getSimpleName() + ".EXTRA_DEVICE_CONTEXT";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected OnboardingNetworkChecker f19742k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected DeviceContext f19743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected AddDeviceViewType f19744p;

    class a extends IOTRequestSendHelper {
        a() {
        }

        @Override // com.tplinkra.iot.IOTRequestSendHelper
        public Object send(Object obj) {
            return x7.b.i().j(obj).b();
        }
    }

    private AddDeviceViewType uh() {
        com.tplink.hellotp.features.onboarding.b bVarA = d.a(getIntent());
        if (bVarA != null) {
            return bVarA.e0();
        }
        return null;
    }

    private DeviceContext vh() {
        com.tplink.hellotp.features.onboarding.b bVarA = d.a(getIntent());
        if (bVarA != null) {
            return (DeviceContext) bVarA.getData();
        }
        return null;
    }

    @NonNull
    private DeviceType wh() {
        DeviceContext deviceContext = this.f19743o;
        DeviceType deviceTypeFrom = deviceContext != null ? DeviceType.getDeviceTypeFrom(deviceContext) : null;
        return deviceTypeFrom == null ? DeviceType.UNKNOWN : deviceTypeFrom;
    }

    @Override // yk.c
    public AddDeviceViewType e0() {
        return this.f19744p;
    }

    @Override // yk.c
    public void g5() {
        yh();
    }

    @Override // yk.c
    public DeviceContext getDeviceContext() {
        return this.f19743o;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f19742k = new OnboardingNetworkChecker();
        l.x().g(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        l.x().S(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (td0.b.u(this.f19744p)) {
            ((DeviceContextImpl) this.f19743o).setProtocol(Protocol.BLE);
            ((DeviceContextImpl) this.f19743o).setIOTRequestSendHelper(new a());
        } else if (this.f19742k.a(this)) {
            yh();
        } else {
            com.tplink.hellotp.features.setup.a.b(this);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th */
    public P i1() {
        UserContext userContextO = td0.c.o(zd0.a.t(this.f10589a));
        this.f19743o = vh();
        this.f19744p = uh();
        return new b(this.f19743o, userContextO);
    }

    protected void xh(String... strArr) {
        this.f19742k.c(strArr);
    }

    @Override // x7.f
    public void y3(String str) {
        r.a(f19740q, "onWifiStatusChanged status = " + str);
        if (td0.b.u(this.f19744p)) {
            return;
        }
        if (("Connected".equalsIgnoreCase(str) || "Obtaining IP Address".equalsIgnoreCase(str)) && this.f19742k.a(this)) {
            yh();
        }
    }

    protected void yh() {
        com.tplink.hellotp.features.setup.a.e(this, wh());
    }

    @Override // yk.c
    public boolean z9() {
        return this.f19742k.d(this);
    }

    @Override // x7.f
    public void Rf(String str) {
    }

    @Override // yk.c
    public void P2() {
    }
}
