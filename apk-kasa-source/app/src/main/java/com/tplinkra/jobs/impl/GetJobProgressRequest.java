package com.tplinkra.jobs.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class GetJobProgressRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73038a;

    public String getJobKey() {
        return this.f73038a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.getJobProgress;
    }

    public void setJobKey(String str) {
        this.f73038a = str;
    }
}
