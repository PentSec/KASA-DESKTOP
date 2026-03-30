package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeviceResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContextImpl f72885a;

    public DeviceContextImpl getDevice() {
        return this.f72885a;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.f72885a = deviceContextImpl;
    }
}
