package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.RePowerState;
import com.tplinkra.iot.devices.light.AbstractLight;

/* JADX INFO: loaded from: classes7.dex */
public class SetDefaultBehaviorRequest extends Request {
    private LightState hardOn;
    private RePowerState rePowerState;
    private LightState softOn;

    public LightState getHardOn() {
        return this.hardOn;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLight.setDefaultBehavior;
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
