package com.tplinkra.iot.discovery.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContextImpl f72887a;

    public DeviceContextImpl getDevice() {
        return this.f72887a;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.f72887a = deviceContextImpl;
    }
}
