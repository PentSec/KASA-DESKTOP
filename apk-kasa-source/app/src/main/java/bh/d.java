package bh;

import com.tplink.hellotp.model.WirelessBand;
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
import com.tplinkra.iot.devices.router.impl.DisableGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.EnableGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualRequest;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualResponse;
import com.tplinkra.router.iotrouter.IOTRouter;

/* JADX INFO: compiled from: SRGuestWifiSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<bh.b> implements bh.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f1275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RouterDeviceState f1276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTRouter f1277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.util.b f1278e;

    /* JADX INFO: compiled from: SRGuestWifiSettingPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WirelessBand f1279d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, WirelessBand wirelessBand) {
            super(bVar);
            this.f1279d = wirelessBand;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 enable guest wireless: onComplete");
                d.this.B8().l4(this.f1279d, true);
                d.this.D8(this.f1279d, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 enable guest wireless: onException");
                d.this.B8().l4(this.f1279d, false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 enable guest wireless: onFailed");
                d.this.B8().l4(this.f1279d, false);
            }
        }
    }

    /* JADX INFO: compiled from: SRGuestWifiSettingPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WirelessBand f1281d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, WirelessBand wirelessBand) {
            super(bVar);
            this.f1281d = wirelessBand;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 disable guest wireless: onComplete");
                d.this.D8(this.f1281d, false);
                d.this.B8().l4(this.f1281d, false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 disable guest wireless: onException");
                d.this.B8().l4(this.f1281d, true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 disable guest wireless: onFailed");
                d.this.B8().l4(this.f1281d, true);
            }
        }
    }

    /* JADX INFO: compiled from: SRGuestWifiSettingPresenter.java */
    class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PasswordChangeFrequency f1283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f1284e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, PasswordChangeFrequency passwordChangeFrequency, boolean z11) {
            super(bVar);
            this.f1283d = passwordChangeFrequency;
            this.f1284e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 set guest wireless: onComplete");
                d.this.E8(((SetGuestWirelessDualResponse) iOTResponse.getData()).getPassword());
                d.this.F8(this.f1283d);
                d.this.B8().E2(this.f1284e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 set guest wireless: onException ");
                d.this.B8().E2(!this.f1284e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                r.a("SRGuestWifiSettingPresenter", "SR20 set guest wireless: onFailed ");
                d.this.B8().E2(!this.f1284e);
            }
        }
    }

    public d(com.tplink.hellotp.util.b bVar) {
        this.f1278e = bVar;
        this.f1276c = (RouterDeviceState) td0.b.f(bVar.c(), RouterDeviceState.class, "IOT.ROUTER");
        DeviceContext deviceContextC = bVar.c();
        this.f1275b = new IOTContextImpl(bVar.e(), deviceContextC);
        try {
            this.f1277d = (IOTRouter) DeviceFactory.resolve(deviceContextC.getDeviceType(), deviceContextC.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    public void D8(WirelessBand wirelessBand, boolean z11) {
        RouterDeviceState routerDeviceState = this.f1276c;
        if (routerDeviceState != null) {
            if (wirelessBand == WirelessBand.BAND_2G) {
                routerDeviceState.getGuestAccessPoint2g().setEnabled(Boolean.valueOf(z11));
            } else {
                routerDeviceState.getGuestAccessPoint5g().setEnabled(Boolean.valueOf(z11));
            }
        }
    }

    public void E8(String str) {
        if (TextUtils.a(str)) {
            return;
        }
        this.f1276c.getGuestAccessPoint2g().setPassword(str);
        this.f1276c.getGuestAccessPoint5g().setPassword(str);
    }

    public void F8(PasswordChangeFrequency passwordChangeFrequency) {
        RouterDeviceState routerDeviceState = this.f1276c;
        if (routerDeviceState != null) {
            routerDeviceState.getGuestAccessPoint2g().setPasswordChangeFrequency(passwordChangeFrequency);
            this.f1276c.getGuestAccessPoint5g().setPasswordChangeFrequency(passwordChangeFrequency);
        }
    }

    @Override // bh.a
    public void G0(WirelessBand wirelessBand, PasswordChangeFrequency passwordChangeFrequency, boolean z11) {
        SetGuestWirelessDualRequest setGuestWirelessDualRequest = new SetGuestWirelessDualRequest();
        AccessPoint accessPointCopy = this.f1276c.getGuestAccessPoint2g().copy();
        AccessPoint accessPointCopy2 = this.f1276c.getGuestAccessPoint5g().copy();
        accessPointCopy.setPasswordChangeFrequency(passwordChangeFrequency);
        accessPointCopy2.setPasswordChangeFrequency(passwordChangeFrequency);
        setGuestWirelessDualRequest.setWlanConfig2G(accessPointCopy);
        setGuestWirelessDualRequest.setWlanConfig5G(accessPointCopy2);
        this.f1277d.invoke(new IOTRequest(this.f1275b, setGuestWirelessDualRequest), new c(this.f1278e, passwordChangeFrequency, z11));
    }

    @Override // bh.a
    public void d1(WirelessBand wirelessBand) {
        DisableGuestWirelessRequest disableGuestWirelessRequest = new DisableGuestWirelessRequest();
        disableGuestWirelessRequest.setWirelessBand(wirelessBand.toString());
        this.f1277d.invoke(new IOTRequest(this.f1275b, disableGuestWirelessRequest), new b(this.f1278e, wirelessBand));
    }

    @Override // bh.a
    public void m8(WirelessBand wirelessBand) {
        EnableGuestWirelessRequest enableGuestWirelessRequest = new EnableGuestWirelessRequest();
        enableGuestWirelessRequest.setWirelessBand(wirelessBand.toString());
        this.f1277d.invoke(new IOTRequest(this.f1275b, enableGuestWirelessRequest), new a(this.f1278e, wirelessBand));
    }
}
