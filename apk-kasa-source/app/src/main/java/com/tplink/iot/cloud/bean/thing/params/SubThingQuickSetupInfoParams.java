package com.tplink.iot.cloud.bean.thing.params;

import com.google.gson.h;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingQuickSetupInfoParams {

    @c("device_id")
    private String deviceId;
    private h requestData;

    public SubThingQuickSetupInfoParams() {
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public h getRequestData() {
        return this.requestData;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setRequestData(h hVar) {
        this.requestData = hVar;
    }

    public SubThingQuickSetupInfoParams(String str, h hVar) {
        this.deviceId = str;
        this.requestData = hVar;
    }
}
