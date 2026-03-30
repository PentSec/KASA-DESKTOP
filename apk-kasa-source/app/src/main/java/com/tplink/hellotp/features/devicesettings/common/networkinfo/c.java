package com.tplink.hellotp.features.devicesettings.common.networkinfo;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import java.util.List;

/* JADX INFO: compiled from: NetworkInfoComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.devicesettings.common.networkinfo.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f16894c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f16895b;

    /* JADX INFO: compiled from: NetworkInfoComponentPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16896c;

        a(DeviceContext deviceContext) {
            this.f16896c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            List<AccessPoint> wifiInfoList;
            if (!td0.c.c(iOTResponse, GetWiFiInfoResponse.class)) {
                c.this.F8(this.f16896c);
                return;
            }
            GetWiFiInfoResponse getWiFiInfoResponse = (GetWiFiInfoResponse) iOTResponse.getData();
            if (!c.this.C8() || (wifiInfoList = getWiFiInfoResponse.getWifiInfoList()) == null || wifiInfoList.isEmpty()) {
                return;
            }
            c.this.B8().pc(wifiInfoList.get(0));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f16894c, Log.getStackTraceString(iOTResponse.getException()));
            c.this.F8(this.f16896c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16894c, "onFailed to get Wifi info");
            c.this.F8(this.f16896c);
        }
    }

    c(zd0.a aVar) {
        this.f16895b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext) {
        if (C8()) {
            AccessPoint accessPoint = new AccessPoint();
            accessPoint.setRssi(deviceContext.getRSSI());
            B8().p9(accessPoint);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.networkinfo.a
    public void S4(DeviceContext deviceContext) {
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f16895b, deviceContext)).withRequest(new GetWiFiInfoRequest()).build(), new a(deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f16894c, Log.getStackTraceString(e11));
        }
    }
}
