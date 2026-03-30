package com.tplinkra.kasacare.v2.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class IsEligibleForCloudStorageRequest extends Request {
    private Long accountId;
    private String deviceId;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "isEligibleForCloudStorage";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
