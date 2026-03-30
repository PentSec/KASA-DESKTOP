package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetPersonDetectionSensitivityLevelResponse extends Response {
    private Integer dayModeLevel;
    private Integer nightModeLevel;

    public Integer getDayModeLevel() {
        return this.dayModeLevel;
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
