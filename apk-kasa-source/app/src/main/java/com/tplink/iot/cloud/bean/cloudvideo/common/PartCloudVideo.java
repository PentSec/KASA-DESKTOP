package com.tplink.iot.cloud.bean.cloudvideo.common;

/* JADX INFO: loaded from: classes4.dex */
public class PartCloudVideo {
    private long duration;
    private String m3u8;
    private long startTimestamp;
    private String uri;
    private long uriExpiresAt;

    public long getDuration() {
        return this.duration;
    }

    public String getM3u8() {
        return this.m3u8;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public String getUri() {
        return this.uri;
    }

    public long getUriExpiresAt() {
        return this.uriExpiresAt;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setM3u8(String str) {
        this.m3u8 = str;
    }

    public void setStartTimestamp(long j11) {
        this.startTimestamp = j11;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUriExpiresAt(long j11) {
        this.uriExpiresAt = j11;
    }
}
