package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.DeviceRefreshToken;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceRefreshTokenRequest extends Request {
    private DeviceRefreshToken deviceRefreshToken;

    public DeviceRefreshToken getDeviceRefreshToken() {
        return this.deviceRefreshToken;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.updateDeviceRefreshToken;
    }

    public void setDeviceRefreshToken(DeviceRefreshToken deviceRefreshToken) {
        this.deviceRefreshToken = deviceRefreshToken;
    }
}
