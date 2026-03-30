package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveTerminalRequest extends Request {
    private Long accountId;
    private String terminalId;

    public Long getAccountId() {
        return this.accountId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.retrieveTerminal;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
