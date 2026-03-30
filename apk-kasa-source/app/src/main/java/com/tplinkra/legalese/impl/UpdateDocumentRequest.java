package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.Document;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateDocumentRequest extends Request {
    private Document document;

    public Document getDocument() {
        return this.document;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateDocument";
    }

    public void setDocument(Document document) {
        this.document = document;
    }
}
