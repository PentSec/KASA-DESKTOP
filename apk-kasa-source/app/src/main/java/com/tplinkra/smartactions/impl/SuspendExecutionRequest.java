package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class SuspendExecutionRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73547id;

    public String getId() {
        return this.f73547id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.suspendExecution;
    }

    public void setId(String str) {
        this.f73547id = str;
    }
}
