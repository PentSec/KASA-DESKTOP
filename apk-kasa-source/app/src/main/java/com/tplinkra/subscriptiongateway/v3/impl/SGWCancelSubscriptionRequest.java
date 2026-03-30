package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWCancelSubscriptionRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73624id;

    public String getId() {
        return this.f73624id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "cancelSubscription";
    }

    public void setId(String str) {
        this.f73624id = str;
    }
}
