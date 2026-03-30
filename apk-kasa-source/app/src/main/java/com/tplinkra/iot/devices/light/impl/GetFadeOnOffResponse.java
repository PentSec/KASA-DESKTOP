package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.FadeOnOffState;

/* JADX INFO: loaded from: classes7.dex */
public class GetFadeOnOffResponse extends Response {
    private FadeOnOffState fadeOff;
    private FadeOnOffState fadeOn;

    public FadeOnOffState getFadeOff() {
        return this.fadeOff;
    }

    public FadeOnOffState getFadeOn() {
        return this.fadeOn;
    }

    public void setFadeOff(FadeOnOffState fadeOnOffState) {
        this.fadeOff = fadeOnOffState;
    }

    public void setFadeOn(FadeOnOffState fadeOnOffState) {
        this.fadeOn = fadeOnOffState;
    }
}
