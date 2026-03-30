package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateLightTimerResponse extends Response {
    String conflictId;

    public String getConflictId() {
        return this.conflictId;
    }

    public void setConflictId(String str) {
        this.conflictId = str;
    }
}
