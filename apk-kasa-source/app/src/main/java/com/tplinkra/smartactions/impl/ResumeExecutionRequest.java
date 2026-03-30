package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class ResumeExecutionRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73543id;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.resumeExecution;
    }
}
