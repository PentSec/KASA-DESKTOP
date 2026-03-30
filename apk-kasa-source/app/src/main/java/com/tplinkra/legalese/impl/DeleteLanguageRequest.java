package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteLanguageRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73243id;

    public Long getId() {
        return this.f73243id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteLanguage";
    }

    public void setId(Long l11) {
        this.f73243id = l11;
    }
}
