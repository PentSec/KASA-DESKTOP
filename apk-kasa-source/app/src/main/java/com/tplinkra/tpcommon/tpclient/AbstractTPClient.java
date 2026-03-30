package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.device.DeviceClient;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractTPClient implements DeviceClient<TPDeviceResponse> {
    protected IOTContext iotContext;
    protected IOTRequest iotRequest;
    protected Object request;

    public AbstractTPClient(IOTRequest iOTRequest, Object obj) {
        this.iotContext = null;
        this.iotRequest = iOTRequest;
        this.iotContext = iOTRequest.getIotContext();
        this.request = obj;
    }

    @Override // java.util.concurrent.Callable
    public TPDeviceResponse call() {
        return send();
    }
}
