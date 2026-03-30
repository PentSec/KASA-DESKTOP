package com.tplink.iot.cloud.bean.cloudvideo.common;

/* JADX INFO: loaded from: classes4.dex */
public class HasVideoTime {
    private String deviceLocalTime;
    private long utcTime;

    public String getDeviceLocalTime() {
        return this.deviceLocalTime;
    }

    public long getUtcTime() {
        return this.utcTime;
    }

    public void setDeviceLocalTime(String str) {
        this.deviceLocalTime = str;
    }

    public void setUtcTime(long j11) {
        this.utcTime = j11;
    }
}
