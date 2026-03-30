package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCTaxOrder;

/* JADX INFO: loaded from: classes7.dex */
public class KCCreateTaxOrderRecordRequest extends KCRequest {
    private KCTaxOrder taxOrder;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createTaxOrderRecord";
    }

    public KCTaxOrder getTaxOrder() {
        return this.taxOrder;
    }

    public void setTaxOrder(KCTaxOrder kCTaxOrder) {
        this.taxOrder = kCTaxOrder;
    }
}
