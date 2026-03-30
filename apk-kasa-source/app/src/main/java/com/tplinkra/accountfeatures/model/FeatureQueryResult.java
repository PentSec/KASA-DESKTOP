package com.tplinkra.accountfeatures.model;

/* JADX INFO: loaded from: classes4.dex */
public class FeatureQueryResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f72102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Feature f72103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f72104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f72105f;

    public static final class FeatureQueryResultBuilder {
        private FeatureQueryResultBuilder() {
        }
    }

    public Long getAccountId() {
        return this.f72101b;
    }

    public Boolean getAvailable() {
        return this.f72102c;
    }

    public String getDeviceId() {
        return this.f72100a;
    }

    public Integer getErrorCode() {
        return this.f72105f;
    }

    public Boolean getFailed() {
        return this.f72104e;
    }

    public Feature getFeature() {
        return this.f72103d;
    }

    public void setAccountId(Long l11) {
        this.f72101b = l11;
    }

    public void setAvailable(Boolean bool) {
        this.f72102c = bool;
    }

    public void setDeviceId(String str) {
        this.f72100a = str;
    }

    public void setErrorCode(Integer num) {
        this.f72105f = num;
    }

    public void setFailed(Boolean bool) {
        this.f72104e = bool;
    }

    public void setFeature(Feature feature) {
        this.f72103d = feature;
    }
}
