package com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting;

import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessResponse;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualRequest;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualResponse;
import com.tplinkra.router.iotrouter.IOTRouter;
import java.util.List;

/* JADX INFO: compiled from: SRGuestWifiSettingActivityPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.b> implements com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f17461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTRouter f17462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RouterDeviceState f17463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.util.b f17464e;

    /* JADX INFO: compiled from: SRGuestWifiSettingActivityPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetGuestWirelessResponse) || !c.this.C8()) {
                return;
            }
            List<AccessPoint> accessPoints = ((GetGuestWirelessResponse) iOTResponse.getData()).getAccessPoints();
            c.this.B8().E7(accessPoints.get(0), accessPoints.get(1));
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 get guest wireless: onComplete");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 get guest wireless: onException");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 get guest wireless: onFailed");
        }
    }

    /* JADX INFO: compiled from: SRGuestWifiSettingActivityPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f17466d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, String str) {
            super(bVar);
            this.f17466d = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onComplete");
                c.this.D8(this.f17466d);
                c.this.B8().m();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onException " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onFailed " + iOTResponse.getErrorCode());
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRGuestWifiSettingActivityPresenter.java */
    class C0296c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PasswordChangeFrequency f17468d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0296c(com.tplink.hellotp.util.b bVar, PasswordChangeFrequency passwordChangeFrequency) {
            super(bVar);
            this.f17468d = passwordChangeFrequency;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onComplete");
                c.this.D8(((SetGuestWirelessDualResponse) iOTResponse.getData()).getPassword());
                c.this.E8(this.f17468d);
                c.this.B8().m();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onException " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("SRGuestWifiSettingActivityPresenter", "SR20 set guest wireless: onFailed " + iOTResponse.getErrorCode());
        }
    }

    public c(com.tplink.hellotp.util.b bVar) {
        this.f17464e = bVar;
        this.f17463d = (RouterDeviceState) td0.b.f(bVar.c(), RouterDeviceState.class, "IOT.ROUTER");
        DeviceContext deviceContextC = bVar.c();
        this.f17461b = new IOTContextImpl(bVar.e(), deviceContextC);
        try {
            this.f17462c = (IOTRouter) DeviceFactory.resolve(deviceContextC.getDeviceType(), deviceContextC.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    public void D8(String str) {
        if (TextUtils.a(str)) {
            return;
        }
        this.f17463d.getGuestAccessPoint2g().setPassword(str);
        this.f17463d.getGuestAccessPoint5g().setPassword(str);
    }

    public void E8(PasswordChangeFrequency passwordChangeFrequency) {
        if (passwordChangeFrequency != null) {
            this.f17463d.getGuestAccessPoint2g().setPasswordChangeFrequency(passwordChangeFrequency);
            this.f17463d.getGuestAccessPoint5g().setPasswordChangeFrequency(passwordChangeFrequency);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.a
    public void I3(String str) {
        SetGuestWirelessDualRequest setGuestWirelessDualRequest = new SetGuestWirelessDualRequest();
        AccessPoint accessPointCopy = this.f17463d.getGuestAccessPoint2g().copy();
        AccessPoint accessPointCopy2 = this.f17463d.getGuestAccessPoint5g().copy();
        accessPointCopy.setPassword(str);
        accessPointCopy2.setPassword(str);
        setGuestWirelessDualRequest.setWlanConfig2G(accessPointCopy);
        setGuestWirelessDualRequest.setWlanConfig5G(accessPointCopy2);
        this.f17462c.invoke(new IOTRequest(this.f17461b, setGuestWirelessDualRequest), new b(this.f17464e, str));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.a
    public void U7() {
        this.f17462c.invoke(new IOTRequest(this.f17461b, new GetGuestWirelessRequest()), new a(this.f17464e));
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.a
    public void W3(PasswordChangeFrequency passwordChangeFrequency) {
        SetGuestWirelessDualRequest setGuestWirelessDualRequest = new SetGuestWirelessDualRequest();
        AccessPoint accessPointCopy = this.f17463d.getGuestAccessPoint2g().copy();
        AccessPoint accessPointCopy2 = this.f17463d.getGuestAccessPoint5g().copy();
        accessPointCopy.setPasswordChangeFrequency(passwordChangeFrequency);
        accessPointCopy2.setPasswordChangeFrequency(passwordChangeFrequency);
        setGuestWirelessDualRequest.setWlanConfig2G(accessPointCopy);
        setGuestWirelessDualRequest.setWlanConfig5G(accessPointCopy2);
        this.f17462c.invoke(new IOTRequest(this.f17461b, setGuestWirelessDualRequest), new C0296c(this.f17464e, passwordChangeFrequency));
    }
}
