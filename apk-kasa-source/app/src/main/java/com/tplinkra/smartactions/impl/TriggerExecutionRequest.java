package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.events.Message;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.model.behavior.ConcurrentExecutionBehavior;
import com.tplinkra.smartactions.model.execution.ExecutionPlan;

/* JADX INFO: loaded from: classes7.dex */
public class TriggerExecutionRequest extends Request {
    private Long accountId;
    private ConcurrentExecutionBehavior concExecBehavior;
    private ExecutionPlan executionPlan;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73548id;
    private Message message;

    public Long getAccountId() {
        return this.accountId;
    }

    public ConcurrentExecutionBehavior getConcExecBehavior() {
        return this.concExecBehavior;
    }

    public ExecutionPlan getExecutionPlan() {
        return this.executionPlan;
    }

    public String getId() {
        return this.f73548id;
    }

    public Message getMessage() {
        return this.message;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.triggerExecution;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setConcExecBehavior(ConcurrentExecutionBehavior concurrentExecutionBehavior) {
        this.concExecBehavior = concurrentExecutionBehavior;
    }

    public void setExecutionPlan(ExecutionPlan executionPlan) {
        this.executionPlan = executionPlan;
    }

    public void setId(String str) {
        this.f73548id = str;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}
