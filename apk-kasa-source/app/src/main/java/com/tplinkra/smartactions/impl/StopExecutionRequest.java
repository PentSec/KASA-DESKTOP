package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class StopExecutionRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73546id;

    public String getId() {
        return this.f73546id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.stopExecution;
    }

    public void setId(String str) {
        this.f73546id = str;
    }
}
