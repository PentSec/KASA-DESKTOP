package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.model.RuleInfo;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveRuleInfoRequest extends ListingRequest {
    private RuleInfo ruleInfo;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.retrieveRuleInfo;
    }

    public RuleInfo getRuleInfo() {
        return this.ruleInfo;
    }

    public void setRuleInfo(RuleInfo ruleInfo) {
        this.ruleInfo = ruleInfo;
    }
}
