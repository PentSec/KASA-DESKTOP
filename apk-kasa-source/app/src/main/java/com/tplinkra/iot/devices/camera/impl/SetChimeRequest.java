package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetChimeRequest extends Request {
    private Long duration;

    public Long getDuration() {
        return this.duration;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setChime;
    }

    public void setDuration(Long l11) {
        this.duration = l11;
    }
}
