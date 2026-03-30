package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceFirstBindDateRequest extends Request {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.getDeviceFirstBindDate;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
