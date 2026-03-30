package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWBillingInfo;

/* JADX INFO: loaded from: classes7.dex */
public class SGWUpdateBillingInfoRequest extends SGWRequest {
    private Long accountId;
    private SGWBillingInfo billingInfo;

    public Long getAccountId() {
        return this.accountId;
    }

    public SGWBillingInfo getBillingInfo() {
        return this.billingInfo;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateBillingInfo";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setBillingInfo(SGWBillingInfo sGWBillingInfo) {
        this.billingInfo = sGWBillingInfo;
    }
}
