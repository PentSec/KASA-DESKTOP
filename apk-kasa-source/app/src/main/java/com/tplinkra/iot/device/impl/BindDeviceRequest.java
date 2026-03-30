package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class BindDeviceRequest extends Request {
    private Long accountId;
    private DeviceContextImpl device;
    private String email;
    private Long syncedOn;

    public Long getAccountId() {
        return this.accountId;
    }

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.bindDevice;
    }

    public Long getSyncedOn() {
        return this.syncedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setSyncedOn(Long l11) {
        this.syncedOn = l11;
    }
}
