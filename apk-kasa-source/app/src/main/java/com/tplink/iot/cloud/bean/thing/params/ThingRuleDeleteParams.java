package com.tplink.iot.cloud.bean.thing.params;

import com.tplink.iot.cloud.enumerate.ThingRuleType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleDeleteParams {
    private boolean removeAll;
    private List<String> ruleIds;
    private ThingRuleType ruleType;

    public ThingRuleDeleteParams() {
    }

    public List<String> getRuleIds() {
        return this.ruleIds;
    }

    public ThingRuleType getRuleType() {
        return this.ruleType;
    }

    public boolean isRemoveAll() {
        return this.removeAll;
    }

    public void setRemoveAll(boolean z11) {
        this.removeAll = z11;
    }

    public void setRuleIds(List<String> list) {
        this.ruleIds = list;
    }

    public void setRuleType(ThingRuleType thingRuleType) {
        this.ruleType = thingRuleType;
    }

    public ThingRuleDeleteParams(boolean z11, ThingRuleType thingRuleType) {
        this.removeAll = z11;
        this.ruleType = thingRuleType;
    }

    public ThingRuleDeleteParams(boolean z11, ThingRuleType thingRuleType, List<String> list) {
        this.removeAll = z11;
        this.ruleType = thingRuleType;
        this.ruleIds = list;
    }
}
