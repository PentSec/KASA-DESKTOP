package com.tplinkra.camera.model;

/* JADX INFO: loaded from: classes7.dex */
public class Quota {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f72230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f72231d;

    public String getConfigKey() {
        return this.f72228a;
    }

    public Long getSnapshotTimeLimit() {
        return this.f72229b;
    }

    public Long getVideoSizeLimit() {
        return this.f72231d;
    }

    public Long getVideoTimeLimit() {
        return this.f72230c;
    }

    public void setConfigKey(String str) {
        this.f72228a = str;
    }

    public void setSnapshotTimeLimit(Long l11) {
        this.f72229b = l11;
    }

    public void setVideoSizeLimit(Long l11) {
        this.f72231d = l11;
    }

    public void setVideoTimeLimit(Long l11) {
        this.f72230c = l11;
    }
}
