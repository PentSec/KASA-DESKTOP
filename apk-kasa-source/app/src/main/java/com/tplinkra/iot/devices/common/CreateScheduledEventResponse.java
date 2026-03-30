package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateScheduledEventResponse extends Response {
    String conflictId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    String f72845id;

    public String getConflictId() {
        return this.conflictId;
    }

    public String getId() {
        return this.f72845id;
    }

    public void setConflictId(String str) {
        this.conflictId = str;
    }

    public void setId(String str) {
        this.f72845id = str;
    }
}
