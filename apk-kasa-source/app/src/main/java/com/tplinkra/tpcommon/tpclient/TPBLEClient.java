package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTRequestSendHelper;

/* JADX INFO: loaded from: classes7.dex */
public class TPBLEClient extends AbstractTPClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOTRequestSendHelper f73664a;

    public TPBLEClient(IOTRequest iOTRequest, Object obj, IOTRequestSendHelper iOTRequestSendHelper) {
        super(iOTRequest, obj);
        this.f73664a = iOTRequestSendHelper;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        IOTRequestSendHelper iOTRequestSendHelper = this.f73664a;
        if (iOTRequestSendHelper == null) {
            throw new IllegalArgumentException("ble send helper is null");
        }
        Object objSend = iOTRequestSendHelper.send(this.request);
        if (objSend instanceof TPDeviceResponse) {
            return (TPDeviceResponse) objSend;
        }
        throw new IllegalArgumentException("response is illegal");
    }
}
