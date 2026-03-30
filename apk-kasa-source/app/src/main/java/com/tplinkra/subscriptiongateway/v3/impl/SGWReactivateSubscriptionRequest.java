package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;

/* JADX INFO: loaded from: classes7.dex */
public class SGWReactivateSubscriptionRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73629id;

    public String getId() {
        return this.f73629id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGatewayV3.reactivateSubscription;
    }

    public void setId(String str) {
        this.f73629id = str;
    }
}
