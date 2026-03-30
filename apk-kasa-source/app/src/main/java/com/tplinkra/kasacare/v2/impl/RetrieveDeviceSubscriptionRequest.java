package com.tplinkra.kasacare.v2.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeviceSubscriptionRequest extends Request {
    private Long accountId;
    private String deviceId;
    private Boolean expandSubscription;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public Boolean getExpandSubscription() {
        return this.expandSubscription;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveDeviceSubscription";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setExpandSubscription(Boolean bool) {
        this.expandSubscription = bool;
    }
}
