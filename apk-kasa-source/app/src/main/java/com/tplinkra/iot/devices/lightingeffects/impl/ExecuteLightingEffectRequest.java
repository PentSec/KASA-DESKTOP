package com.tplinkra.iot.devices.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;

/* JADX INFO: loaded from: classes7.dex */
public class ExecuteLightingEffectRequest extends Request {
    private DeviceLightingEffect lightingEffect;

    public DeviceLightingEffect getLightingEffect() {
        return this.lightingEffect;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return DeviceLightingEffects.executeLightingEffect;
    }

    public void setLightingEffect(DeviceLightingEffect deviceLightingEffect) {
        this.lightingEffect = deviceLightingEffect;
    }
}
