package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RestoreRuleResponse extends Response {
    private String accountId;
    private String ruleId;

    public String getAccountId() {
        return this.accountId;
    }

    public String getRuleId() {
        return this.ruleId;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setRuleId(String str) {
        this.ruleId = str;
    }
}
