package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.model.execution.ExecutionPlan;

/* JADX INFO: loaded from: classes7.dex */
public class CreateExecutionPlanRequest extends Request {
    private Long accountId;
    private ExecutionPlan executionPlan;

    public Long getAccountId() {
        return this.accountId;
    }

    public ExecutionPlan getExecutionPlan() {
        return this.executionPlan;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.createExecutionPlan;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setExecutionPlan(ExecutionPlan executionPlan) {
        this.executionPlan = executionPlan;
    }
}
