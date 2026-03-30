package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.legalese.model.LegalDocument;

/* JADX INFO: loaded from: classes7.dex */
public class CreateNewLegalDocumentRevisionResponse extends Response {
    private LegalDocument legalDocument;

    public LegalDocument getLegalDocument() {
        return this.legalDocument;
    }

    public void setLegalDocument(LegalDocument legalDocument) {
        this.legalDocument = legalDocument;
    }
}
