package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveUserConsentRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73255id;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f73255id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveUserConsent";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f73255id = str;
    }
}
