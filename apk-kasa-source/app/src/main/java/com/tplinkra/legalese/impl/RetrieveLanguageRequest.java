package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLanguageRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73252id;

    public Long getId() {
        return this.f73252id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveLanguage";
    }

    public void setId(Long l11) {
        this.f73252id = l11;
    }
}
