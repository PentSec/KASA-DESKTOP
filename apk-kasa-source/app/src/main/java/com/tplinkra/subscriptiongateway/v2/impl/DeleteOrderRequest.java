package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteOrderRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73599id;

    public Long getId() {
        return this.f73599id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteOrder";
    }

    public void setId(Long l11) {
        this.f73599id = l11;
    }
}
