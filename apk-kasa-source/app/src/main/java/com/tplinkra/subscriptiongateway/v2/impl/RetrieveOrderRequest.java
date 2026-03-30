package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveOrderRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73608id;

    public Long getId() {
        return this.f73608id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveOrder";
    }

    public void setId(Long l11) {
        this.f73608id = l11;
    }
}
