package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeviceRequest extends Request {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDevice";
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
