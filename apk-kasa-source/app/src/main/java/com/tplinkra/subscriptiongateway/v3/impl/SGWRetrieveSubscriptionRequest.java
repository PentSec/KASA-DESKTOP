package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveSubscriptionRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73635id;

    public String getId() {
        return this.f73635id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveSubscription";
    }

    public void setId(String str) {
        this.f73635id = str;
    }
}
