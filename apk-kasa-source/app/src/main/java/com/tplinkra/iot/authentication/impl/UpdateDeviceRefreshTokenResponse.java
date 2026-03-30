package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.DeviceRefreshToken;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDeviceRefreshTokenResponse extends Response {
    private DeviceRefreshToken deviceRefreshToken;

    public DeviceRefreshToken getDeviceRefreshToken() {
        return this.deviceRefreshToken;
    }

    public void setDeviceRefreshToken(DeviceRefreshToken deviceRefreshToken) {
        this.deviceRefreshToken = deviceRefreshToken;
    }
}
