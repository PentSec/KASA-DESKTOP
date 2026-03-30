package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteWeekdayRoutineRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72866id;

    public String getId() {
        return this.f72866id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.deleteWeekdayRoutine;
    }

    public void setId(String str) {
        this.f72866id = str;
    }
}
