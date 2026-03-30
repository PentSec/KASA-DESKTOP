package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCTaxRefund;

/* JADX INFO: loaded from: classes7.dex */
public class KCCreateRefundResponse extends Response {
    private KCTaxRefund refund;

    public KCTaxRefund getRefund() {
        return this.refund;
    }

    public void setRefund(KCTaxRefund kCTaxRefund) {
        this.refund = kCTaxRefund;
    }
}
