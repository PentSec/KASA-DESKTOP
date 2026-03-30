package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class AccountSummaryRequest extends Request {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "accountSummary";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public AccountSummaryRequest withAccountId(Long l11) {
        setAccountId(l11);
        return this;
    }
}
