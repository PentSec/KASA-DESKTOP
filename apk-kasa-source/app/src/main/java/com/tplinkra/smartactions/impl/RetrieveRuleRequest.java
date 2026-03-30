package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveRuleRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73545id;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f73545id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.retrieveRule;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f73545id = str;
    }
}
