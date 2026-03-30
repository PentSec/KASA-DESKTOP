package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWDeleteOrderRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73625id;

    public Long getId() {
        return this.f73625id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteOrder";
    }

    public void setId(Long l11) {
        this.f73625id = l11;
    }
}
