package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeviceRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContextImpl f72876a;

    public DeviceContextImpl getDevice() {
        return this.f72876a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDevice";
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.f72876a = deviceContextImpl;
    }
}
