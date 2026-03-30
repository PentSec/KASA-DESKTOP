package com.tplinkra.kasacare.v2.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class GetApplicableBillingCyclesRequest extends Request {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "getApplicableBillingCycles";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }
}
