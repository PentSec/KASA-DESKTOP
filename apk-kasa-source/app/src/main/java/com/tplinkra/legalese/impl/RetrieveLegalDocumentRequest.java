package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLegalDocumentRequest extends Request {
    private Boolean all;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73253id;
    private List<String> languages;

    public Boolean getAll() {
        return this.all;
    }

    public Long getId() {
        return this.f73253id;
    }

    public List<String> getLanguages() {
        return this.languages;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveLegalDocument";
    }

    public void setAll(Boolean bool) {
        this.all = bool;
    }

    public void setId(Long l11) {
        this.f73253id = l11;
    }

    public void setLanguages(List<String> list) {
        this.languages = list;
    }
}
