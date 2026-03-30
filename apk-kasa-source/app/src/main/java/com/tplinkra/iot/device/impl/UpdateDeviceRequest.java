package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceRequest extends Request {
    private DeviceContextImpl device;
    private Long syncedOn;

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.updateDevice;
    }

    public Long getSyncedOn() {
        return this.syncedOn;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }

    public void setSyncedOn(Long l11) {
        this.syncedOn = l11;
    }
}
