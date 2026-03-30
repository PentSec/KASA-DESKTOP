package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveRefundRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73634id;

    public Long getId() {
        return this.f73634id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveRefund";
    }

    public void setId(Long l11) {
        this.f73634id = l11;
    }
}
