package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteCountryLegalDocumentRequest extends Request {
    private String countryCode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73240id;
    private String legalDocumentUuid;

    public String getCountryCode() {
        return this.countryCode;
    }

    public Long getId() {
        return this.f73240id;
    }

    public String getLegalDocumentUuid() {
        return this.legalDocumentUuid;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteCountryLegalDocument";
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setId(Long l11) {
        this.f73240id = l11;
    }

    public void setLegalDocumentUuid(String str) {
        this.legalDocumentUuid = str;
    }
}
