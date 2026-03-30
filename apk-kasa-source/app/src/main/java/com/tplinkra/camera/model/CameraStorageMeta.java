package com.tplinkra.camera.model;

/* JADX INFO: loaded from: classes7.dex */
public class CameraStorageMeta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f72194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f72195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f72196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f72197f;

    public Long getAccountId() {
        return this.f72193b;
    }

    public Long getActivitySizeLimit() {
        return this.f72195d;
    }

    public Long getActivityTimeLimit() {
        return this.f72194c;
    }

    public String getDeviceId() {
        return this.f72192a;
    }

    public Long getLastSubscriptionEventTime() {
        return this.f72197f;
    }

    public Long getTotalActivitySize() {
        return this.f72196e;
    }

    public void setAccountId(Long l11) {
        this.f72193b = l11;
    }

    public void setActivitySizeLimit(Long l11) {
        this.f72195d = l11;
    }

    public void setActivityTimeLimit(Long l11) {
        this.f72194c = l11;
    }

    public void setDeviceId(String str) {
        this.f72192a = str;
    }

    public void setLastSubscriptionEventTime(Long l11) {
        this.f72197f = l11;
    }

    public void setTotalActivitySize(Long l11) {
        this.f72196e = l11;
    }
}
