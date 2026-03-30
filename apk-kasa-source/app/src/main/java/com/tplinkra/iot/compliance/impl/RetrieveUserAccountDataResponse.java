package com.tplinkra.iot.compliance.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveUserAccountDataResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72786c;

    public String getComplianceRecordId() {
        return this.f72786c;
    }

    public String getCorrelationId() {
        return this.f72785b;
    }

    public String getUrl() {
        return this.f72784a;
    }

    public void setComplianceRecordId(String str) {
        this.f72786c = str;
    }

    public void setCorrelationId(String str) {
        this.f72785b = str;
    }

    public void setUrl(String str) {
        this.f72784a = str;
    }
}
