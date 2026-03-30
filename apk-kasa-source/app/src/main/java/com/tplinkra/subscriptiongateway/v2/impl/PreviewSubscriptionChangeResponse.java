package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v2.model.Subscription;
import com.tplinkra.subscriptiongateway.v2.model.SubscriptionChangeTimeFrame;

/* JADX INFO: loaded from: classes7.dex */
public class PreviewSubscriptionChangeResponse extends Response {
    private Subscription subscription;
    private SubscriptionChangeTimeFrame timeFrame;

    public Subscription getSubscription() {
        return this.subscription;
    }

    public SubscriptionChangeTimeFrame getTimeFrame() {
        return this.timeFrame;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public void setTimeFrame(SubscriptionChangeTimeFrame subscriptionChangeTimeFrame) {
        this.timeFrame = subscriptionChangeTimeFrame;
    }
}
