package com.tplinkra.tplink.appserver.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RemoveDeviceUserRequest extends AppServerRequest {
    private String deviceId;
    private String ownerEmail;
    private String userEmail;

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "removeDeviceUser";
    }

    public String getOwnerEmail() {
        return this.ownerEmail;
    }

    public String getUserEmail() {
        return this.userEmail;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setOwnerEmail(String str) {
        this.ownerEmail = str;
    }

    public void setUserEmail(String str) {
        this.userEmail = str;
    }
}
