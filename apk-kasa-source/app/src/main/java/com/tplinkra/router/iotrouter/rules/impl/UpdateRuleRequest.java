package com.tplinkra.router.iotrouter.rules.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.router.iotrouter.xml.Rule;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateRuleRequest extends Request {
    private Rule rule;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.updateRule;
    }

    public Rule getRule() {
        return this.rule;
    }

    public void setRule(Rule rule) {
        this.rule = rule;
    }
}
