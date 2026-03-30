package com.tplinkra.iot.devices.light.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.light.AbstractLight;

/* JADX INFO: loaded from: classes7.dex */
public class SetColorTemperatureRequest extends Request {
    private Integer temperature;
    private Integer transitionPeriod;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractLight.setColorTemperature;
    }

    public Integer getTemperature() {
        return this.temperature;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void setTemperature(Integer num) {
        this.temperature = num;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
