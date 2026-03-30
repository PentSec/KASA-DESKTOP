package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.Refund;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateRefundRequest extends SubscriptionGatewayRequest {
    private Refund refund;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateRefund";
    }

    public Refund getRefund() {
        return this.refund;
    }

    public void setRefund(Refund refund) {
        this.refund = refund;
    }
}
