package com.tplinkra.kasacare.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class KCRetrieveSubscriptionRequest extends KCRequest {
    private Long accountId;
    private Boolean forceRefresh;
    private String subscriptionId;

    public Long getAccountId() {
        return this.accountId;
    }

    public Boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveSubscription";
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setForceRefresh(Boolean bool) {
        this.forceRefresh = bool;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
