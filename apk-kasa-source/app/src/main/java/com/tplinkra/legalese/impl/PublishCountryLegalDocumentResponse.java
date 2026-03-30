package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.legalese.model.CountryLegalDocument;

/* JADX INFO: loaded from: classes7.dex */
public class PublishCountryLegalDocumentResponse extends Response {
    private CountryLegalDocument countryLegalDocument;

    public CountryLegalDocument getCountryLegalDocument() {
        return this.countryLegalDocument;
    }

    public void setCountryLegalDocument(CountryLegalDocument countryLegalDocument) {
        this.countryLegalDocument = countryLegalDocument;
    }
}
