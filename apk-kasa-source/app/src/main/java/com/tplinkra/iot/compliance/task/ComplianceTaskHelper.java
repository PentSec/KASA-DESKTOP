package com.tplinkra.iot.compliance.task;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.compliance.AbstractCompliance;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceTaskHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOTRequest f72803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractCompliance f72804b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IOTRequest f72805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractCompliance f72806b;

        public ComplianceTaskHelper a() {
            ComplianceTaskHelper complianceTaskHelper = new ComplianceTaskHelper();
            complianceTaskHelper.f72804b = this.f72806b;
            complianceTaskHelper.f72803a = this.f72805a;
            return complianceTaskHelper;
        }

        public Builder b(AbstractCompliance abstractCompliance) {
            this.f72806b = abstractCompliance;
            return this;
        }

        public Builder c(IOTRequest iOTRequest) {
            this.f72805a = iOTRequest;
            return this;
        }
    }

    public static Builder c() {
        return new Builder();
    }
}
