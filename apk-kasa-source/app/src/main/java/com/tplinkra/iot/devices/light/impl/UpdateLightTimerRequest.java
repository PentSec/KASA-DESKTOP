package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.light.model.LightTimer;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateLightTimerRequest extends Request {
    private LightTimer timer;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateTimer";
    }

    public LightTimer getTimer() {
        return this.timer;
    }

    public void setTimer(LightTimer lightTimer) {
        this.timer = lightTimer;
    }
}
