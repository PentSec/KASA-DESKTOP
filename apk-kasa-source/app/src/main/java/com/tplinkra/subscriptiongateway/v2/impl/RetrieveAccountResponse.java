package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v2.model.PaymentProfile;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountResponse extends Response {
    private PaymentProfile account;

    public PaymentProfile getAccount() {
        return this.account;
    }

    public void setAccount(PaymentProfile paymentProfile) {
        this.account = paymentProfile;
    }
}
