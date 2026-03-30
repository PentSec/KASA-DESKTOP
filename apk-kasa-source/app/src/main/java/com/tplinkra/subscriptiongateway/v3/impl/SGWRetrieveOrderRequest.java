package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveOrderRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73632id;

    public Long getId() {
        return this.f73632id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveOrder";
    }

    public void setId(Long l11) {
        this.f73632id = l11;
    }
}
