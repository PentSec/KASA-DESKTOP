package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceTimeParams {
    private Integer latitude;
    private Integer longitude;
    private String region;

    @c("time_diff")
    private int timeDiff;
    private long timestamp;

    public DeviceTimeParams() {
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getRegion() {
        return this.region;
    }

    public int getTimeDiff() {
        return this.timeDiff;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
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

    public DeviceTimeParams(long j11, int i11, String str) {
        this.timestamp = j11;
        this.timeDiff = i11;
        this.region = str;
    }
}
