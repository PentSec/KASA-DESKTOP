package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.ForceLampState;

/* JADX INFO: loaded from: classes7.dex */
public class SetForceLampStateRequest extends Request {
    private ForceLampState state;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setForceLampState;
    }

    public ForceLampState getState() {
        return this.state;
    }

    public void setState(ForceLampState forceLampState) {
        this.state = forceLampState;
    }
}
