package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLatestLegalDocumentsRequest extends Request {
    private String country;

    public String getCountry() {
        return this.country;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveLatestLegalDocuments";
    }

    public void setCountry(String str) {
        this.country = str;
    }
}
