package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveWhitelistRecordRequest extends Request {
    private Long accountId;
    private String email;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getEmail() {
        return this.email;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveWhitelistRecord;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setEmail(String str) {
        this.email = str;
    }
}
