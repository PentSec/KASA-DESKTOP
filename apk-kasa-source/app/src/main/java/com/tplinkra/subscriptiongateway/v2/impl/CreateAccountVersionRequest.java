package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;
import com.tplinkra.subscriptiongateway.v2.model.AccountVersion;

/* JADX INFO: loaded from: classes7.dex */
public class CreateAccountVersionRequest extends SubscriptionGatewayRequest {
    private AccountVersion accountVersion;

    public AccountVersion getAccountVersion() {
        return this.accountVersion;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.createAccountVersion;
    }

    public void setAccountVersion(AccountVersion accountVersion) {
        this.accountVersion = accountVersion;
    }
}
