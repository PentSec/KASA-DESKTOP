package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class PublishLegalDocumentRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73248id;

    public Long getId() {
        return this.f73248id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "publishLegalDocument";
    }

    public void setId(Long l11) {
        this.f73248id = l11;
    }
}
