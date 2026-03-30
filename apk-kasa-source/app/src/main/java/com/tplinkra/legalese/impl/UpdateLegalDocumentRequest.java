package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.LegalDocument;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateLegalDocumentRequest extends Request {
    private LegalDocument legalDocument;

    public LegalDocument getLegalDocument() {
        return this.legalDocument;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateLegalDocument";
    }

    public void setLegalDocument(LegalDocument legalDocument) {
        this.legalDocument = legalDocument;
    }
}
