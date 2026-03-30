package com.tplinkra.iot.devices.lightingeffects.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;

/* JADX INFO: loaded from: classes7.dex */
public class GetLightingEffectUsageRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72863id;

    public String getId() {
        return this.f72863id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return DeviceLightingEffects.getLightingEffectUsage;
    }

    public void setId(String str) {
        this.f72863id = str;
    }
}
