package com.tplinkra.kasacare.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class KCCancelSubscriptionRequest extends KCRequest {
    private Long accountId;
    private String subscriptionId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "cancelSubscription";
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
