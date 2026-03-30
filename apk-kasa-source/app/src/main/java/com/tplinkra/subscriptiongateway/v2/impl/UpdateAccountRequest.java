package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.PaymentProfile;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateAccountRequest extends SubscriptionGatewayRequest {
    private PaymentProfile account;

    public PaymentProfile getAccount() {
        return this.account;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateAccount";
    }

    public void setAccount(PaymentProfile paymentProfile) {
        this.account = paymentProfile;
    }
}
