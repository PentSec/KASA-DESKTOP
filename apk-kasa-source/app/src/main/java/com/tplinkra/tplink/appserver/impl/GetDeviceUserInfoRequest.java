package com.tplinkra.tplink.appserver.impl;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceUserInfoRequest extends AppServerRequest {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getDeviceUserInfo";
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
