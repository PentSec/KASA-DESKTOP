package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v3.model.SGWTaxOrder;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveOrderResponse extends Response {
    private SGWTaxOrder order;

    public SGWTaxOrder getOrder() {
        return this.order;
    }

    public void setOrder(SGWTaxOrder sGWTaxOrder) {
        this.order = sGWTaxOrder;
    }
}
