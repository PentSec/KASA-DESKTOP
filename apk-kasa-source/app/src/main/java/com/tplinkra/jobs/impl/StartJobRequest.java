package com.tplinkra.jobs.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class StartJobRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f73041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f73042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f73043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f73044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f73045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f73046g;

    public Long getFetchRecordsInterval() {
        return this.f73041b;
    }

    public Integer getFetchRecordsPageSize() {
        return this.f73042c;
    }

    public String getJobKey() {
        return this.f73040a;
    }

    public Integer getLogSummaryAfterNr() {
        return this.f73043d;
    }

    public Integer getMaxProgressCheckAttemptsNr() {
        return this.f73044e;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.startJob;
    }

    public Long getProgressCheckInterval() {
        return this.f73046g;
    }

    public Long getTerminationTimeout() {
        return this.f73045f;
    }

    public void setFetchRecordsInterval(Long l11) {
        this.f73041b = l11;
    }

    public void setFetchRecordsPageSize(Integer num) {
        this.f73042c = num;
    }

    public void setJobKey(String str) {
        this.f73040a = str;
    }

    public void setLogSummaryAfterNr(Integer num) {
        this.f73043d = num;
    }

    public void setMaxProgressCheckAttemptsNr(Integer num) {
        this.f73044e = num;
    }

    public void setProgressCheckInterval(Long l11) {
        this.f73046g = l11;
    }

    public void setTerminationTimeout(Long l11) {
        this.f73045f = l11;
    }
}
