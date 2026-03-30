package com.tplinkra.jobs.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class StopJobRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f73049b;

    public String getJobKey() {
        return this.f73048a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.stopJob;
    }

    public Boolean getTerminate() {
        return this.f73049b;
    }

    public void setJobKey(String str) {
        this.f73048a = str;
    }

    public void setTerminate(Boolean bool) {
        this.f73049b = bool;
    }
}
