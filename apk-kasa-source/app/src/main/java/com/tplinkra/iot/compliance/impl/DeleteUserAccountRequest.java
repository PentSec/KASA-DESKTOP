package com.tplinkra.iot.compliance.impl;

import com.google.gson.j;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.compliance.AbstractCompliance;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteUserAccountRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f72752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f72753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f72755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72757h;

    public Long getAccountId() {
        return this.f72752c;
    }

    public String getComplianceRecordId() {
        return this.f72754e;
    }

    public String getCorrelationId() {
        return this.f72750a;
    }

    public String getEmail() {
        return this.f72751b;
    }

    public j getMetadata() {
        return this.f72753d;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCompliance.deleteUserAccount;
    }

    public String getSource() {
        return this.f72756g;
    }

    public String getTargetRegion() {
        return this.f72757h;
    }

    public Integer getTimeoutInSecs() {
        return this.f72755f;
    }

    public void setAccountId(Long l11) {
        this.f72752c = l11;
    }

    public void setComplianceRecordId(String str) {
        this.f72754e = str;
    }

    public void setCorrelationId(String str) {
        this.f72750a = str;
    }

    public void setEmail(String str) {
        this.f72751b = str;
    }

    public void setMetadata(j jVar) {
        this.f72753d = jVar;
    }

    public void setSource(String str) {
        this.f72756g = str;
    }

    public void setTargetRegion(String str) {
        this.f72757h = str;
    }

    public void setTimeoutInSecs(Integer num) {
        this.f72755f = num;
    }
}
