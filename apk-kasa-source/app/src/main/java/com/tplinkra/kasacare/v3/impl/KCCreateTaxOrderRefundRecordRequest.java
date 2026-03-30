package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCTaxRefundRecord;

/* JADX INFO: loaded from: classes7.dex */
public class KCCreateTaxOrderRefundRecordRequest extends KCRequest {
    private KCTaxRefundRecord refund;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createTaxRefundOrderRecord";
    }

    public KCTaxRefundRecord getRefund() {
        return this.refund;
    }

    public void setRefund(KCTaxRefundRecord kCTaxRefundRecord) {
        this.refund = kCTaxRefundRecord;
    }
}
