package com.tplinkra.iot.compliance.model;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceFSConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72788b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72790b;

        public ComplianceFSConfig a() {
            ComplianceFSConfig complianceFSConfig = new ComplianceFSConfig();
            complianceFSConfig.setModule(this.f72789a);
            complianceFSConfig.setBasePath(this.f72790b);
            return complianceFSConfig;
        }

        public Builder b(String str) {
            this.f72790b = str;
            return this;
        }

        public Builder c(String str) {
            this.f72789a = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder a() {
        return new Builder();
    }

    public String getBasePath() {
        return this.f72788b;
    }

    public String getModule() {
        return this.f72787a;
    }

    public void setBasePath(String str) {
        this.f72788b = str;
    }

    public void setModule(String str) {
        this.f72787a = str;
    }
}
