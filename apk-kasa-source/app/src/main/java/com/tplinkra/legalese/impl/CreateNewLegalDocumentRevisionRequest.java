package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateNewLegalDocumentRevisionRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73239id;

    public Long getId() {
        return this.f73239id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createNewLegalDocumentRevision";
    }

    public void setId(Long l11) {
        this.f73239id = l11;
    }
}
