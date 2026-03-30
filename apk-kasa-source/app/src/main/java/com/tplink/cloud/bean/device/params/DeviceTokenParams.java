package com.tplink.cloud.bean.device.params;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTokenParams {
    private String deviceToken;
    private String serviceId;

    public DeviceTokenParams() {
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public void setDeviceToken(String str) {
        this.deviceToken = str;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public DeviceTokenParams(String str, String str2) {
        this.serviceId = str;
        this.deviceToken = str2;
    }
}
