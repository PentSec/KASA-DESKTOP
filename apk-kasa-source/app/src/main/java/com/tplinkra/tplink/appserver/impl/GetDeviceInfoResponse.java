package com.tplinkra.tplink.appserver.impl;

import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceInfoResponse extends AppServerResponse {
    private DeviceContextImpl device;

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }
}
