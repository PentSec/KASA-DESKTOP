package com.tplinkra.tplink.appserver.impl;

import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceInfoRequest extends AppServerRequest {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.getDeviceInfo;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
