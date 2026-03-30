package com.tplink.libtpnetwork.IoTNetwork.bean.common;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceTimeInfo {
    private String region;

    @c("time_diff")
    private int timeDiff;
    private long timestamp;

    public String getRegion() {
        return this.region;
    }

    public int getTimeDiff() {
        return this.timeDiff;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setTimeDiff(int i11) {
        this.timeDiff = i11;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }
}
