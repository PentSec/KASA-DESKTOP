package com.tplinkra.iot.devices.dimmablesmartswitch.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;

/* JADX INFO: loaded from: classes7.dex */
public class SetSupHoldOnRequest extends Request {
    Integer hoTime;
    Integer supHoldOn;

    public Integer getHoTime() {
        return this.hoTime;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.setSupHoldOn;
    }

    public Integer getSupHoldOn() {
        return this.supHoldOn;
    }

    public void setHoldOnConfig(Integer num, Integer num2) {
        this.supHoldOn = num;
        this.hoTime = num2;
    }
}
