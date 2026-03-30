package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.NightVisionMode;

/* JADX INFO: loaded from: classes7.dex */
public class SetNightVisionModeRequest extends Request {
    private NightVisionMode nightVisionMode;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setNightVisionMode;
    }

    public NightVisionMode getNightVisionMode() {
        return this.nightVisionMode;
    }

    public void setNightVisionMode(NightVisionMode nightVisionMode) {
        this.nightVisionMode = nightVisionMode;
    }
}
