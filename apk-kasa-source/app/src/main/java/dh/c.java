package dh;

import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.DisableWirelessRequest;
import com.tplinkra.iot.devices.router.impl.EnableWirelessRequest;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import com.tplinkra.router.iotrouter.IOTRouter;

/* JADX INFO: compiled from: SRWifiEnableStatusPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<dh.b> implements dh.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f74706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTRouter f74707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RouterDeviceState f74708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.util.b f74709e;

    /* JADX INFO: compiled from: SRWifiEnableStatusPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WirelessBand f74710d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, WirelessBand wirelessBand) {
            super(bVar);
            this.f74710d = wirelessBand;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(true, true);
                c.this.E8(this.f74710d, true);
                r.a("SRWifiEnableStatusPresenter", "SR20 enableWireless: onComplete");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(false, true);
                c.this.E8(this.f74710d, false);
                r.a("SRWifiEnableStatusPresenter", "SR20 enableWireless: onException");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(false, true);
                c.this.E8(this.f74710d, false);
                r.a("SRWifiEnableStatusPresenter", "SR20 enableWireless: onFailed");
            }
        }
    }

    /* JADX INFO: compiled from: SRWifiEnableStatusPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ WirelessBand f74712d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, WirelessBand wirelessBand) {
            super(bVar);
            this.f74712d = wirelessBand;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(false, true);
                c.this.E8(this.f74712d, false);
                r.a("SRWifiEnableStatusPresenter", "SR20 disableWireless: onComplete");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(true, true);
                c.this.E8(this.f74712d, true);
                r.a("SRWifiEnableStatusPresenter", "SR20 disableWireless: onException");
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().setEnableState(true, true);
                c.this.E8(this.f74712d, true);
                r.a("SRWifiEnableStatusPresenter", "SR20 disableWireless: onFailed");
            }
        }
    }

    public c(com.tplink.hellotp.util.b bVar) {
        this.f74709e = bVar;
        this.f74708d = (RouterDeviceState) td0.b.f(bVar.c(), RouterDeviceState.class, "IOT.ROUTER");
        DeviceContext deviceContextC = bVar.c();
        this.f74706b = new IOTContextImpl(bVar.e(), deviceContextC);
        try {
            this.f74707c = (IOTRouter) DeviceFactory.resolve(deviceContextC.getDeviceType(), deviceContextC.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E8(WirelessBand wirelessBand, boolean z11) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f74708d.getAccessPoint2g().setEnabled(Boolean.valueOf(z11));
        } else {
            this.f74708d.getAccessPoint5g().setEnabled(Boolean.valueOf(z11));
        }
    }

    @Override // dh.a
    public void D2(WirelessBand wirelessBand) {
        EnableWirelessRequest enableWirelessRequest = new EnableWirelessRequest();
        enableWirelessRequest.setWirelessBand(wirelessBand.toString());
        this.f74707c.invoke(new IOTRequest(this.f74706b, enableWirelessRequest), new a(this.f74709e, wirelessBand));
    }

    @Override // dh.a
    public void W2(WirelessBand wirelessBand) {
        DisableWirelessRequest disableWirelessRequest = new DisableWirelessRequest();
        disableWirelessRequest.setWirelessBand(wirelessBand.toString());
        this.f74707c.invoke(new IOTRequest(this.f74706b, disableWirelessRequest), new b(this.f74709e, wirelessBand));
    }
}
