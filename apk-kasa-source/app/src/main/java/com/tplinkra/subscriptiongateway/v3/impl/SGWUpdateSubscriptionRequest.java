package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class SGWUpdateSubscriptionRequest extends SGWRequest {
    private SGWSubscription subscription;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateSubscription";
    }

    public SGWSubscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(SGWSubscription sGWSubscription) {
        this.subscription = sGWSubscription;
    }
}
