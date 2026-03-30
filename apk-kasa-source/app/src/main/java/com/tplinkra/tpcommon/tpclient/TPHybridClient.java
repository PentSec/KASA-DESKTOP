package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes7.dex */
public class TPHybridClient extends AbstractTPClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKLogger f73675a = SDKLogger.v(TPHybridClient.class);

    public TPHybridClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    private TPDeviceResponse a() {
        return new TPTCPClient(this.iotRequest, this.request).send();
    }

    private TPDeviceResponse b() {
        return new TPUDPClient(this.iotRequest, this.request).send();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        String strA0 = Utils.A0(this.request);
        DeviceContext deviceContextA = IOTUtils.A(this.iotRequest);
        if (deviceContextA == null) {
            deviceContextA = IOTUtils.t(this.iotRequest);
        }
        f73675a.x("IP Address: %s, Request: %s", deviceContextA.getIPAddress(), strA0);
        b();
        return a();
    }
}
