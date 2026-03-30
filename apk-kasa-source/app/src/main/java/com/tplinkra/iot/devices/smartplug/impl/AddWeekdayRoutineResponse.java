package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class AddWeekdayRoutineResponse extends Response {
    private String conflictId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72865id;

    public String getConflictId() {
        return this.conflictId;
    }

    public String getId() {
        return this.f72865id;
    }

    public void setConflictId(String str) {
        this.conflictId = str;
    }

    public void setId(String str) {
        this.f72865id = str;
    }
}
