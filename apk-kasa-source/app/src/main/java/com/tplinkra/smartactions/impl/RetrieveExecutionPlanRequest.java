package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveExecutionPlanRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73544id;
    private String ruleId;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f73544id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.retrieveExecutionPlan;
    }

    public String getRuleId() {
        return this.ruleId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f73544id = str;
    }

    public void setRuleId(String str) {
        this.ruleId = str;
    }
}
