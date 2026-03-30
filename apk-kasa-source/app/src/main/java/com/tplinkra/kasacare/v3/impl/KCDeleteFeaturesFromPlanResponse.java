package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCPlan;

/* JADX INFO: loaded from: classes7.dex */
public class KCDeleteFeaturesFromPlanResponse extends Response {
    private KCPlan plan;

    public KCPlan getPlan() {
        return this.plan;
    }

    public void setPlan(KCPlan kCPlan) {
        this.plan = kCPlan;
    }
}
