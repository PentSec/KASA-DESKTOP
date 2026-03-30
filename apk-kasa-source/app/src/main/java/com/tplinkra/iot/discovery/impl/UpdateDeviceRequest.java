package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContextImpl f72886a;

    public DeviceContextImpl getDevice() {
        return this.f72886a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.updateDevice;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.f72886a = deviceContextImpl;
    }
}
