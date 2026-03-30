package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteLegalDocumentTypeRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73245id;

    public Long getId() {
        return this.f73245id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteLegalDocumentType";
    }

    public void setId(Long l11) {
        this.f73245id = l11;
    }
}
