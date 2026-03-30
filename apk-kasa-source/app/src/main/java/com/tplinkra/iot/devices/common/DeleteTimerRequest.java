package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteTimerRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72848id;

    public String getId() {
        return this.f72848id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteTimer";
    }

    public void setId(String str) {
        this.f72848id = str;
    }
}
