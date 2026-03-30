package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWTaxRefund;

/* JADX INFO: loaded from: classes7.dex */
public class SGWUpdateRefundRequest extends SGWRequest {
    private SGWTaxRefund refund;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateRefund";
    }

    public SGWTaxRefund getRefund() {
        return this.refund;
    }

    public void setRefund(SGWTaxRefund sGWTaxRefund) {
        this.refund = sGWTaxRefund;
    }
}
