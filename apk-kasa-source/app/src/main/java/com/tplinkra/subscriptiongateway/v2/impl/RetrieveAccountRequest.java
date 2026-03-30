package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73606id;

    public Long getId() {
        return this.f73606id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveAccount";
    }

    public void setId(Long l11) {
        this.f73606id = l11;
    }
}
