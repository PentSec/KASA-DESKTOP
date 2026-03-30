package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;

/* JADX INFO: loaded from: classes7.dex */
public class SetLightRelayStateResponse extends SetRelayStateResponse {
    private LightState lightState;

    public LightState getLightState() {
        return this.lightState;
    }

    public void setLightState(LightState lightState) {
        this.lightState = lightState;
    }
}
