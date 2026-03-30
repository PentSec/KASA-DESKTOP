package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteScheduledEventRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72847id;

    public String getId() {
        return this.f72847id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteScheduledEvent";
    }

    public void setId(String str) {
        this.f72847id = str;
    }
}
