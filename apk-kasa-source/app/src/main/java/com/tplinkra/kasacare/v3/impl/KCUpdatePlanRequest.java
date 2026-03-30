package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCPlan;

/* JADX INFO: loaded from: classes7.dex */
public class KCUpdatePlanRequest extends KCRequest {
    private KCPlan plan;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updatePlan";
    }

    public KCPlan getPlan() {
        return this.plan;
    }

    public void setPlan(KCPlan kCPlan) {
        this.plan = kCPlan;
    }
}
