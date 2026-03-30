package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeviceRequest extends Request {
    private String deviceId;
    private Boolean reset;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDevice";
    }

    public Boolean getReset() {
        return this.reset;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setReset(Boolean bool) {
        this.reset = bool;
    }
}
