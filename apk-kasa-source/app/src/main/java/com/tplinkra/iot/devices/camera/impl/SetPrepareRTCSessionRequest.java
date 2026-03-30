package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPrepareRTCSessionRequest extends Request {
    private String sessionId;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setPrepareRTCSession;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }
}
