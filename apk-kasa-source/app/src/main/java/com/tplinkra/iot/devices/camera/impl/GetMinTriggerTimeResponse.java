package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetMinTriggerTimeResponse extends Response {
    private Integer dayModeValue;
    private Integer nightModeValue;

    public Integer getDayModeValue() {
        return this.dayModeValue;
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
