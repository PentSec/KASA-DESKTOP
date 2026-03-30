package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteCloudStorageEligibleDeviceRequest extends Request {
    private Long accountId;
    private String deviceId;
    private Boolean isCloudStorageEnabled;
    private Boolean sendNotificationToDevice;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteCloudStorageEligibleDevice";
    }

    public Boolean getSendNotificationToDevice() {
        return this.sendNotificationToDevice;
    }

    public Boolean getisCloudStorageEnabled() {
        return this.isCloudStorageEnabled;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSendNotificationToDevice(Boolean bool) {
        this.sendNotificationToDevice = bool;
    }

    public void setisCloudStorageEnabled(Boolean bool) {
        this.isCloudStorageEnabled = bool;
    }
}
