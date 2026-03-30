package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.smartactions.model.execution.PlanItemStep;

/* JADX INFO: loaded from: classes7.dex */
public class RunExecutionPlanItemStepResponse extends Response {
    private PlanItemStep planItemStep;

    public PlanItemStep getPlanItemStep() {
        return this.planItemStep;
    }

    public void setPlanItemStep(PlanItemStep planItemStep) {
        this.planItemStep = planItemStep;
    }
}
