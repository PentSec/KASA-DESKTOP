package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.ForceLampState;

/* JADX INFO: loaded from: classes7.dex */
public class GetForceLampStateResponse extends Response {
    private ForceLampState state;

    public ForceLampState getState() {
        return this.state;
    }

    public void setState(ForceLampState forceLampState) {
        this.state = forceLampState;
    }
}
