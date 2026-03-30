package cl;

import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.ScanType;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: NoNetworkDetectedPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements cl.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2070d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f2071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f2072c;

    /* JADX INFO: compiled from: NoNetworkDetectedPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f2070d, "scanWifiNetWork onComplete");
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            ScanWiFiResponse scanWiFiResponse = (ScanWiFiResponse) iOTResponse.getData();
            ScanNetwork scanNetwork = new ScanNetwork(scanWiFiResponse.getWpa3Support(), scanWiFiResponse.getAccessPoints());
            if (c.this.C8()) {
                c.this.B8().ca(scanNetwork);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f2070d, "scanWifiNetWork onException " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                c.this.B8().ca(null);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f2070d, "scanWifiNetWork onFailed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().ca(null);
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        if (deviceContext != null) {
            try {
                this.f2071b = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
                this.f2072c = ContextFactory.b(userContext, deviceContext);
                if (td0.b.J(deviceContext)) {
                    ((UserContextImpl) userContext).setEmail("kasa@tp-link.net");
                }
            } catch (UnknownDeviceException unused) {
                r.b(f2070d, " UnknownDeviceException");
            }
        }
    }

    @Override // cl.a
    public void K() {
        if (this.f2071b != null) {
            ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
            scanWiFiRequest.setRefresh(1);
            scanWiFiRequest.setScanType(ScanType.FAST);
            if (td0.b.j0(this.f2072c.getDeviceContext())) {
                scanWiFiRequest.setBand(WirelessBand.BAND_2G);
            }
            this.f2071b.invoke(new IOTRequest(this.f2072c, scanWiFiRequest), new a());
        }
    }
}
