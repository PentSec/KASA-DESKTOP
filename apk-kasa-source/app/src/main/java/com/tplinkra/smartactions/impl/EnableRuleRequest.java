package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class EnableRuleRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73542id;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f73542id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.enableRule;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f73542id = str;
    }
}
