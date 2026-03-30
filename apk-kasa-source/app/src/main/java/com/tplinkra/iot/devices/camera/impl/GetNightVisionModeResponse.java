package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.camera.NightVisionMode;

/* JADX INFO: loaded from: classes7.dex */
public class GetNightVisionModeResponse extends Response {
    private NightVisionMode nightVisionMode;

    public NightVisionMode getNightVisionMode() {
        return this.nightVisionMode;
    }

    public void setNightVisionMode(NightVisionMode nightVisionMode) {
        this.nightVisionMode = nightVisionMode;
    }
}
