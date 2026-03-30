package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveRefundRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73610id;

    public Long getId() {
        return this.f73610id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveRefund";
    }

    public void setId(Long l11) {
        this.f73610id = l11;
    }
}
