package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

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
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.ScanType;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.List;

/* JADX INFO: compiled from: NetworkListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.onboarding.wifisetup.networklist.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f19932d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f19933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f19934c;

    /* JADX INFO: compiled from: NetworkListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f19932d, "scanWifiNetWork onComplete");
            if (c.this.C8()) {
                c.this.B8().pb(true);
            }
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            ScanWiFiResponse scanWiFiResponse = (ScanWiFiResponse) iOTResponse.getData();
            List<AccessPoint> accessPoints = scanWiFiResponse.getAccessPoints();
            ScanNetwork scanNetwork = new ScanNetwork(scanWiFiResponse.getWpa3Support(), accessPoints);
            if (!c.this.C8() || accessPoints.size() <= 0) {
                return;
            }
            c.this.B8().l8(scanNetwork);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f19932d, "scanWifiNetWork onException " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                c.this.B8().pb(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f19932d, "scanWifiNetWork onFailed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().pb(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().pb(true);
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        if (deviceContext != null) {
            try {
                this.f19933b = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
                this.f19934c = ContextFactory.b(userContext, deviceContext);
                if (td0.b.J(deviceContext)) {
                    ((UserContextImpl) userContext).setEmail("kasa@tp-link.net");
                }
            } catch (UnknownDeviceException unused) {
                r.b(f19932d, " UnknownDeviceException");
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.a
    public void K() {
        if (this.f19933b != null) {
            ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
            scanWiFiRequest.setRefresh(1);
            scanWiFiRequest.setScanType(ScanType.FAST);
            if (td0.b.j0(this.f19934c.getDeviceContext())) {
                scanWiFiRequest.setBand(WirelessBand.BAND_2G);
            }
            this.f19933b.invoke(new IOTRequest(this.f19934c, scanWiFiRequest), new a());
        }
    }
}
