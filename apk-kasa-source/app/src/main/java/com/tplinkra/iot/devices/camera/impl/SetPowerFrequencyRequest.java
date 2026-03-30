package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetPowerFrequencyRequest extends Request {
    private Integer frequency;

    public Integer getFrequency() {
        return this.frequency;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setPowerFrequency;
    }

    public void setFrequency(Integer num) {
        this.frequency = num;
    }
}
