package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.smartactions.model.RuleInfo;

/* JADX INFO: loaded from: classes7.dex */
public class CreateRuleInfoResponse extends Response {
    private RuleInfo ruleInfo;

    public RuleInfo getRuleInfo() {
        return this.ruleInfo;
    }

    public void setRuleInfo(RuleInfo ruleInfo) {
        this.ruleInfo = ruleInfo;
    }
}
