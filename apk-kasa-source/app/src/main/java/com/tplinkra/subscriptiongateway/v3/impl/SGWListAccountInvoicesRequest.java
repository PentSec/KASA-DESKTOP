package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes7.dex */
public class SGWListAccountInvoicesRequest extends ListingRequest {
    private String version;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listAccountInvoices";
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
