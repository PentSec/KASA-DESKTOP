package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.RePowerState;

/* JADX INFO: loaded from: classes7.dex */
public class GetDefaultBehaviorResponse extends Response {
    private LightState hardOn;
    private RePowerState rePowerState;
    private LightState softOn;

    public LightState getHardOn() {
        return this.hardOn;
    }

    public RePowerState getRePowerState() {
        return this.rePowerState;
    }

    public LightState getSoftOn() {
        return this.softOn;
    }

    public void setHardOn(LightState lightState) {
        this.hardOn = lightState;
    }

    public void setRePowerState(RePowerState rePowerState) {
        this.rePowerState = rePowerState;
    }

    public void setSoftOn(LightState lightState) {
        this.softOn = lightState;
    }
}
