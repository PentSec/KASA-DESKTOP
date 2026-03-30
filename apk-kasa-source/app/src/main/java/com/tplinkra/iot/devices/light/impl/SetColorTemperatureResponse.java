package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: loaded from: classes7.dex */
public class SetColorTemperatureResponse extends Response {
    private LightState lightState;

    public LightState getLightState() {
        return this.lightState;
    }

    public void setLightState(LightState lightState) {
        this.lightState = lightState;
    }
}
