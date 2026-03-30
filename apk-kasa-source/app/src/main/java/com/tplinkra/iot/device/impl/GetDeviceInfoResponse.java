package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceInfoResponse extends Response {
    private DeviceContextImpl deviceContext;

    public DeviceContextImpl getDeviceContext() {
        return this.deviceContext;
    }

    public void setDeviceContext(DeviceContextImpl deviceContextImpl) {
        this.deviceContext = deviceContextImpl;
    }
}
