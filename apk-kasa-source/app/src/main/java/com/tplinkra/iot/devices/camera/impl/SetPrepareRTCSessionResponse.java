package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class SetPrepareRTCSessionResponse extends Response {
    private String deviceId;
    private String sessionId;
    private Boolean speakerOccupied;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Boolean getSpeakerOccupied() {
        return this.speakerOccupied;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSpeakerOccupied(Boolean bool) {
        this.speakerOccupied = bool;
    }
}
