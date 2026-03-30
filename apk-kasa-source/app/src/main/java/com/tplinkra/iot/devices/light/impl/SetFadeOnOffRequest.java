package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.common.FadeOnOffState;
import com.tplinkra.iot.devices.light.AbstractLight;

/* JADX INFO: loaded from: classes7.dex */
public class SetFadeOnOffRequest extends Request {
    private FadeOnOffState fadeOff;
    private FadeOnOffState fadeOn;

    public FadeOnOffState getFadeOff() {
        return this.fadeOff;
    }

    public FadeOnOffState getFadeOn() {
        return this.fadeOn;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLight.setFadeOnOff;
    }

    public void setFadeOff(FadeOnOffState fadeOnOffState) {
        this.fadeOff = fadeOnOffState;
    }

    public void setFadeOn(FadeOnOffState fadeOnOffState) {
        this.fadeOn = fadeOnOffState;
    }
}
