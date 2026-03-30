package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceContextResponse extends Response {
    private DeviceContextImpl deviceContext;

    public DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.deviceContext = (DeviceContextImpl) deviceContext;
    }
}
