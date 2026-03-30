package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.Language;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLanguageRequest extends Request {
    private Language language;

    public Language getLanguage() {
        return this.language;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createLanguage";
    }

    public void setLanguage(Language language) {
        this.language = language;
    }
}
