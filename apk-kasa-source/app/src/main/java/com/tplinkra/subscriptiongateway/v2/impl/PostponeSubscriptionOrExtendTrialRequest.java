package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;
import com.tplinkra.subscriptiongateway.v2.model.Subscription;

/* JADX INFO: loaded from: classes7.dex */
public class PostponeSubscriptionOrExtendTrialRequest extends SubscriptionGatewayRequest {
    private Boolean bulk;
    private Long nextRenewalDate;
    private Subscription subscription;

    public Boolean getBulk() {
        return this.bulk;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGateway.postponeSubscriptionOrExtendTrial;
    }

    public Long getNextRenewalDate() {
        return this.nextRenewalDate;
    }

    public Subscription getSubscription() {
        return this.subscription;
    }

    public void setBulk(Boolean bool) {
        this.bulk = bool;
    }

    public void setNextRenewalDate(Long l11) {
        this.nextRenewalDate = l11;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }
}
