package com.tplinkra.iot.compliance.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.model.ReportComplianceStatus;

/* JADX INFO: loaded from: classes7.dex */
public class ReportComplianceStatusRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ReportComplianceStatus f72765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72766g;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f72770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f72771e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ReportComplianceStatus f72772f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f72773g;

        public ReportComplianceStatusRequest a() {
            ReportComplianceStatusRequest reportComplianceStatusRequest = new ReportComplianceStatusRequest();
            reportComplianceStatusRequest.setComplianceRecordId(this.f72767a);
            reportComplianceStatusRequest.setCorrelationId(this.f72768b);
            reportComplianceStatusRequest.setModule(this.f72769c);
            reportComplianceStatusRequest.setType(this.f72770d);
            reportComplianceStatusRequest.setRegion(this.f72771e);
            reportComplianceStatusRequest.setStatus(this.f72772f);
            reportComplianceStatusRequest.setMsg(this.f72773g);
            return reportComplianceStatusRequest;
        }

        public Builder b(String str) {
            this.f72767a = str;
            return this;
        }

        public Builder c(String str) {
            this.f72768b = str;
            return this;
        }

        public Builder d(String str) {
            this.f72769c = str;
            return this;
        }

        public Builder e(String str) {
            this.f72773g = str;
            return this;
        }

        public Builder f(String str) {
            this.f72771e = str;
            return this;
        }

        public Builder g(ReportComplianceStatus reportComplianceStatus) {
            this.f72772f = reportComplianceStatus;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder a() {
        return new Builder();
    }

    public String getComplianceRecordId() {
        return this.f72760a;
    }

    public String getCorrelationId() {
        return this.f72761b;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCompliance.reportComplianceStatus;
    }

    public String getModule() {
        return this.f72762c;
    }

    public String getMsg() {
        return this.f72766g;
    }

    public String getRegion() {
        return this.f72764e;
    }

    public ReportComplianceStatus getStatus() {
        return this.f72765f;
    }

    public String getType() {
        return this.f72763d;
    }

    public void setComplianceRecordId(String str) {
        this.f72760a = str;
    }

    public void setCorrelationId(String str) {
        this.f72761b = str;
    }

    public void setModule(String str) {
        this.f72762c = str;
    }

    public void setMsg(String str) {
        this.f72766g = str;
    }

    public void setRegion(String str) {
        this.f72764e = str;
    }

    public void setStatus(ReportComplianceStatus reportComplianceStatus) {
        this.f72765f = reportComplianceStatus;
    }

    public void setType(String str) {
        this.f72763d = str;
    }
}
