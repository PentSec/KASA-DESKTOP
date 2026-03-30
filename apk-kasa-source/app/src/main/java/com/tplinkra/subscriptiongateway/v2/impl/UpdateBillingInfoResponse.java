package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.BillingInfo;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateBillingInfoResponse extends SubscriptionGatewayResponse {
    private BillingInfo billingInfo;

    public BillingInfo getBillingInfo() {
        return this.billingInfo;
    }

    public void setBillingInfo(BillingInfo billingInfo) {
        this.billingInfo = billingInfo;
    }
}
