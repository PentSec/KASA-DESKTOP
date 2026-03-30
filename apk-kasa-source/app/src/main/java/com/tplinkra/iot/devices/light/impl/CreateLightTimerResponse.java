package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLightTimerResponse extends Response {
    private String conflictId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72861id;

    public String getConflictId() {
        return this.conflictId;
    }

    public String getId() {
        return this.f72861id;
    }

    public void setConflictId(String str) {
        this.conflictId = str;
    }

    public void setId(String str) {
        this.f72861id = str;
    }
}
