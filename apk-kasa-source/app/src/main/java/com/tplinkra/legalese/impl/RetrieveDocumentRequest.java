package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDocumentRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73251id;

    public Long getId() {
        return this.f73251id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveDocument";
    }

    public void setId(Long l11) {
        this.f73251id = l11;
    }
}
