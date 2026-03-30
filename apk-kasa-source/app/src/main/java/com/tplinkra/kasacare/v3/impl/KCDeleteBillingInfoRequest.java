package com.tplinkra.kasacare.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class KCDeleteBillingInfoRequest extends KCRequest {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteBillingInfo";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }
}
