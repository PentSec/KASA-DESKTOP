package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v3.model.SGWSubscription;

/* JADX INFO: loaded from: classes7.dex */
public class SGWCreateSubscriptionChangeResponse extends Response {
    private SGWSubscription subscription;

    public SGWSubscription getSubscription() {
        return this.subscription;
    }

    public void setSubscription(SGWSubscription sGWSubscription) {
        this.subscription = sGWSubscription;
    }
}
