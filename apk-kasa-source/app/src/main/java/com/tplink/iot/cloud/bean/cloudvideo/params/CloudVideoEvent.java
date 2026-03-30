package com.tplink.iot.cloud.bean.cloudvideo.params;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoEvent {

    @c("deviceId")
    private String deviceId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @c("id")
    private String f24845id;

    @c("source")
    private int source;

    public CloudVideoEvent(String str, String str2, int i11) {
        this.f24845id = str;
        this.deviceId = str2;
        this.source = i11;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getId() {
        return this.f24845id;
    }

    public int getSource() {
        return this.source;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setId(String str) {
        this.f24845id = str;
    }

    public void setSource(int i11) {
        this.source = i11;
    }
}
