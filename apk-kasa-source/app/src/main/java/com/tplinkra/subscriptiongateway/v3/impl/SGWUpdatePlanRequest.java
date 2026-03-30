package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.subscriptiongateway.v3.model.SGWPlan;

/* JADX INFO: loaded from: classes7.dex */
public class SGWUpdatePlanRequest extends SGWRequest {
    private SGWPlan plan;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updatePlan";
    }

    public SGWPlan getPlan() {
        return this.plan;
    }

    public void setPlan(SGWPlan sGWPlan) {
        this.plan = sGWPlan;
    }
}
