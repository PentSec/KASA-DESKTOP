package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCTaxRecord;

/* JADX INFO: loaded from: classes7.dex */
public class KCCreateTaxOrderRecordResponse extends Response {
    private KCTaxRecord taxRecord;

    public KCTaxRecord getTaxRecord() {
        return this.taxRecord;
    }

    public void setTaxRecord(KCTaxRecord kCTaxRecord) {
        this.taxRecord = kCTaxRecord;
    }
}
