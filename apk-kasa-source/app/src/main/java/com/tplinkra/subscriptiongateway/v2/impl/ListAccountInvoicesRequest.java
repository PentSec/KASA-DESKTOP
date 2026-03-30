package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.subscriptiongateway.v2.model.InvoiceState;

/* JADX INFO: loaded from: classes7.dex */
public class ListAccountInvoicesRequest extends SubscriptionGatewayListingRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73603id;
    private InvoiceState state;

    public Long getId() {
        return this.f73603id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listAccountInvoices";
    }

    public InvoiceState getState() {
        return this.state;
    }

    public void setId(Long l11) {
        this.f73603id = l11;
    }

    public void setState(InvoiceState invoiceState) {
        this.state = invoiceState;
    }
}
