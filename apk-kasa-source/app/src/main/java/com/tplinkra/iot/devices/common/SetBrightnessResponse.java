package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class SetBrightnessResponse extends Response {
    private LightState lightState;

    public LightState getLightState() {
        return this.lightState;
    }

    public void setLightState(LightState lightState) {
        this.lightState = lightState;
    }
}
