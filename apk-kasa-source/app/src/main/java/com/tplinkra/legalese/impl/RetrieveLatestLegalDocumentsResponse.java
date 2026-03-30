package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.legalese.model.LatestCountryLegalDocuments;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveLatestLegalDocumentsResponse extends Response {
    private LatestCountryLegalDocuments latest;

    public LatestCountryLegalDocuments getLatest() {
        return this.latest;
    }

    public void setLatest(LatestCountryLegalDocuments latestCountryLegalDocuments) {
        this.latest = latestCountryLegalDocuments;
    }
}
