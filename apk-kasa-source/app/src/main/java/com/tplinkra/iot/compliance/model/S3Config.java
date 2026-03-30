package com.tplinkra.iot.compliance.model;

/* JADX INFO: loaded from: classes7.dex */
public class S3Config {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72794c;

    public static final class Builder {
        private Builder() {
        }
    }

    public String getBaseKey() {
        return this.f72794c;
    }

    public String getBucketName() {
        return this.f72793b;
    }

    public String getRegion() {
        return this.f72792a;
    }

    public void setBaseKey(String str) {
        this.f72794c = str;
    }

    public void setBucketName(String str) {
        this.f72793b = str;
    }

    public void setRegion(String str) {
        this.f72792a = str;
    }
}
