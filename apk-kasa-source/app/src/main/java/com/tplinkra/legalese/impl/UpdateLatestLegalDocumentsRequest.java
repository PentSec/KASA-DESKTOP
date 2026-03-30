package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.LatestCountryLegalDocuments;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateLatestLegalDocumentsRequest extends Request {
    private LatestCountryLegalDocuments latest;

    public LatestCountryLegalDocuments getLatest() {
        return this.latest;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateLatestLegalDocuments";
    }

    public void setLatest(LatestCountryLegalDocuments latestCountryLegalDocuments) {
        this.latest = latestCountryLegalDocuments;
    }
}
