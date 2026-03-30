package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class KCRetrieveSessionRequest extends Request {
    private Long accountId;
    private String sessionId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveSession";
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }
}
