package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.model.execution.ExecutionPlan;

/* JADX INFO: loaded from: classes7.dex */
public class RunExecutionPlanRequest extends Request {
    private ExecutionPlan executionPlan;

    public ExecutionPlan getExecutionPlan() {
        return this.executionPlan;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.runExecutionPlan;
    }

    public void setExecutionPlan(ExecutionPlan executionPlan) {
        this.executionPlan = executionPlan;
    }
}
