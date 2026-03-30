package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDocumentRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73242id;
    private Boolean override;

    public Long getId() {
        return this.f73242id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDocument";
    }

    public Boolean getOverride() {
        return this.override;
    }

    public void setId(Long l11) {
        this.f73242id = l11;
    }

    public void setOverride(Boolean bool) {
        this.override = bool;
    }
}
