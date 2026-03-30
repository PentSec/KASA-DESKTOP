package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveBillingInfoRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73607id;

    public Long getId() {
        return this.f73607id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveBillingInfo";
    }

    public void setId(Long l11) {
        this.f73607id = l11;
    }
}
