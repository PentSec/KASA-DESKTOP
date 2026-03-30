package com.tplink.iot.cloud.bean.thing.params;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingAddParams {
    private String category;

    @c("device_id")
    private String deviceId;

    public SubThingAddParams() {
    }

    public String getCategory() {
        return this.category;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public SubThingAddParams(String str, String str2) {
        this.deviceId = str;
        this.category = str2;
    }
}
