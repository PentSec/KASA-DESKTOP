package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCBillingInfo;

/* JADX INFO: loaded from: classes7.dex */
public class KCUpdateBillingInfoRequest extends KCRequest {
    private Long accountId;
    private KCBillingInfo billingInfo;

    public Long getAccountId() {
        return this.accountId;
    }

    public KCBillingInfo getBillingInfo() {
        return this.billingInfo;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateBillingInfo";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setBillingInfo(KCBillingInfo kCBillingInfo) {
        this.billingInfo = kCBillingInfo;
    }
}
