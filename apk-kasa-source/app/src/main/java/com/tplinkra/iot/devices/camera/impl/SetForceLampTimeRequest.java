package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.SpotlightTime;

/* JADX INFO: loaded from: classes7.dex */
public class SetForceLampTimeRequest extends Request {
    private SpotlightTime value;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setForceLampTime;
    }

    public SpotlightTime getValue() {
        return this.value;
    }

    public void setValue(SpotlightTime spotlightTime) {
        this.value = spotlightTime;
    }
}
