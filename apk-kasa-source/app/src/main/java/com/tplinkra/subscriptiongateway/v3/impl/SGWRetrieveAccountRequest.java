package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveAccountRequest extends SGWRequest {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveAccount";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }
}
