package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public class ReopenAccountRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73605id;

    public Long getId() {
        return this.f73605id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.reopenAccount;
    }

    public void setId(Long l11) {
        this.f73605id = l11;
    }
}
