package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.LegalDocumentType;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLegalDocumentTypeRequest extends Request {
    private LegalDocumentType legalDocumentType;

    public LegalDocumentType getLegalDocumentType() {
        return this.legalDocumentType;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createLegalDocumentType";
    }

    public void setLegalDocumentType(LegalDocumentType legalDocumentType) {
        this.legalDocumentType = legalDocumentType;
    }
}
