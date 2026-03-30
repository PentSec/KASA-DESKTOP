package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveInvoiceRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73631id;

    public Long getId() {
        return this.f73631id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGatewayV3.retrieveInvoice;
    }

    public void setId(Long l11) {
        this.f73631id = l11;
    }
}
