package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.AccountVersion;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountVersionResponse extends SubscriptionGatewayResponse {
    private AccountVersion accountVersion;

    public AccountVersion getAccountVersion() {
        return this.accountVersion;
    }

    public void setAccountVersion(AccountVersion accountVersion) {
        this.accountVersion = accountVersion;
    }
}
