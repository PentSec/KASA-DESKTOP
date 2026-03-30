package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWDeleteRefundRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73627id;

    public Long getId() {
        return this.f73627id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteRefund";
    }

    public void setId(Long l11) {
        this.f73627id = l11;
    }
}
