package com.tplinkra.subscriptiongateway.v2.impl;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteBillingInfoRequest extends SubscriptionGatewayRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73598id;

    public Long getId() {
        return this.f73598id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteBillingInfo";
    }

    public void setId(Long l11) {
        this.f73598id = l11;
    }
}
