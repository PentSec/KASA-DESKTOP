package com.tplinkra.iot.devices.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class StopLightingEffectExecutionRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return DeviceLightingEffects.stopLightingEffectExecution;
    }
}
