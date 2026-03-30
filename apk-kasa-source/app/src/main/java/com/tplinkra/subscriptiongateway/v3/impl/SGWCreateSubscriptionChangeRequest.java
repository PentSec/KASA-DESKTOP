package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;
import com.tplinkra.subscriptiongateway.v3.model.SGWSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class SGWCreateSubscriptionChangeRequest extends SGWRequest {
    private SGWSubscription subscription;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGatewayV3.createSubscriptionChange;
    }

    public SGWSubscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(SGWSubscription sGWSubscription) {
        this.subscription = sGWSubscription;
    }
}
