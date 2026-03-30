package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetSensitivityLevelRequest extends Request {
    private Integer dayModeLevel;
    private Integer nightModeLevel;

    public Integer getDayModeLevel() {
        return this.dayModeLevel;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setSensitivityLevel;
    }

    public Integer getNightModeLevel() {
        return this.nightModeLevel;
    }

    public void setDayModeLevel(Integer num) {
        this.dayModeLevel = num;
    }

    public void setNightModeLevel(Integer num) {
        this.nightModeLevel = num;
    }
}
