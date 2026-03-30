package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;

/* JADX INFO: loaded from: classes7.dex */
public class SetMotionSensorCodeTimeRequest extends Request {
    private Integer codeTime;

    public Integer getCodeTime() {
        return this.codeTime;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.setMotionSensorCodeTime;
    }

    public void setCodeTime(Integer num) {
        this.codeTime = num;
    }
}
