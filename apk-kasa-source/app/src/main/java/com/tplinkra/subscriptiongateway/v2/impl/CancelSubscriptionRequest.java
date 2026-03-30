package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.Subscription;

/* JADX INFO: loaded from: classes7.dex */
public class CancelSubscriptionRequest extends SubscriptionGatewayRequest {
    private Subscription subscription;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "cancelSubscription";
    }

    public Subscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }
}
