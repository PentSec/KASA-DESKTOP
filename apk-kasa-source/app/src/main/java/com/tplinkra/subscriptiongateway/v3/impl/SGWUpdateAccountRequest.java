package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWAccount;

/* JADX INFO: loaded from: classes7.dex */
public class SGWUpdateAccountRequest extends SGWRequest {
    private SGWAccount account;

    public SGWAccount getAccount() {
        return this.account;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateAccount";
    }

    public void setAccount(SGWAccount sGWAccount) {
        this.account = sGWAccount;
    }
}
