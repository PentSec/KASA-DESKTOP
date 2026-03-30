package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractVideoOnDemandCamera;

/* JADX INFO: loaded from: classes7.dex */
public class GetDetectEventStateRequest extends Request {
    private Long timestamp;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractVideoOnDemandCamera.getDetectEventState;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }
}
