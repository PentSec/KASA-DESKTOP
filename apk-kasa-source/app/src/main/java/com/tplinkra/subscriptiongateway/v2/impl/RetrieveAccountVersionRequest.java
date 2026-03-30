package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountVersionRequest extends SubscriptionGatewayRequest {
    private Long accountId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.retrieveAccountVersion;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }
}
