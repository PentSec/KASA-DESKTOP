package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;

/* JADX INFO: loaded from: classes7.dex */
public class SetPreferredStateRequest extends Request {
    LightState lightState;
    DeviceLightingEffect lightingEffect;

    public LightState getLightState() {
        return this.lightState;
    }

    public DeviceLightingEffect getLightingEffect() {
        return this.lightingEffect;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "setPreferredState";
    }

    public void setLightState(LightState lightState) {
        this.lightState = lightState;
    }

    public void setLightingEffect(DeviceLightingEffect deviceLightingEffect) {
        this.lightingEffect = deviceLightingEffect;
    }
}
