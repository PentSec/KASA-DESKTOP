package com.tplinkra.accountfeatures.model;

/* JADX INFO: loaded from: classes4.dex */
public class FeatureQueryOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72099c;

    public static final class FeatureQueryOptionBuilder {
        private FeatureQueryOptionBuilder() {
        }
    }

    public Long getAccountId() {
        return this.f72097a;
    }

    public String getDeviceId() {
        return this.f72098b;
    }

    public String getFeatureId() {
        return this.f72099c;
    }

    public void setAccountId(Long l11) {
        this.f72097a = l11;
    }

    public void setDeviceId(String str) {
        this.f72098b = str;
    }

    public void setFeatureId(String str) {
        this.f72099c = str;
    }
}
