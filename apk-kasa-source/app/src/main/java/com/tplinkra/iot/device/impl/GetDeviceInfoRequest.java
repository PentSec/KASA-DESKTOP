package com.tplinkra.iot.device.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.device.AbstractDevice;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceInfoRequest extends Request {
    private Boolean checkForParentChildDevices;
    private String deviceId;

    public Boolean getCheckForParentChildDevices() {
        return this.checkForParentChildDevices;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDevice.getDeviceInfo;
    }

    public void setCheckForParentChildDevices(Boolean bool) {
        this.checkForParentChildDevices = bool;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
