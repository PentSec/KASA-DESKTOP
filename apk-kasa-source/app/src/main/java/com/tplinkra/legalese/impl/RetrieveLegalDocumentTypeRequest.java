package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLegalDocumentTypeRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73254id;
    private String type;

    public Long getId() {
        return this.f73254id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveLegalDocumentType";
    }

    public String getType() {
        return this.type;
    }

    public void setId(Long l11) {
        this.f73254id = l11;
    }

    public void setType(String str) {
        this.type = str;
    }
}
