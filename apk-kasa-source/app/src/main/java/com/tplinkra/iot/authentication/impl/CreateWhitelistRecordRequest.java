package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.WhitelistRecord;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateWhitelistRecordRequest extends Request {
    private WhitelistRecord whitelistRecord;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.createWhitelistRecord;
    }

    public WhitelistRecord getWhitelistRecord() {
        return this.whitelistRecord;
    }

    public void setWhitelistRecord(WhitelistRecord whitelistRecord) {
        this.whitelistRecord = whitelistRecord;
    }
}
