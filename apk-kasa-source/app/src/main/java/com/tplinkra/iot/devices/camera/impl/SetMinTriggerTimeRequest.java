package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetMinTriggerTimeRequest extends Request {
    private Integer dayModeValue;
    private Integer nightModeValue;

    public Integer getDayModeValue() {
        return this.dayModeValue;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setMinTriggerTime;
    }

    public Integer getNightModeValue() {
        return this.nightModeValue;
    }

    public void setDayModeValue(Integer num) {
        this.dayModeValue = num;
    }

    public void setNightModeValue(Integer num) {
        this.nightModeValue = num;
    }
}
