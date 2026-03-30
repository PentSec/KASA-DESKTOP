package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWTaxOrder;

/* JADX INFO: loaded from: classes7.dex */
public class SGWCreateOrderRequest extends SGWRequest {
    private SGWTaxOrder order;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createOrder";
    }

    public SGWTaxOrder getOrder() {
        return this.order;
    }

    public void setOrder(SGWTaxOrder sGWTaxOrder) {
        this.order = sGWTaxOrder;
    }
}
