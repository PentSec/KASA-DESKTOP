package com.tplinkra.iot.compliance.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteUserAccountResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72759b;

    public String getComplianceRecordId() {
        return this.f72759b;
    }

    public String getCorrelationId() {
        return this.f72758a;
    }

    public void setComplianceRecordId(String str) {
        this.f72759b = str;
    }

    public void setCorrelationId(String str) {
        this.f72758a = str;
    }
}
