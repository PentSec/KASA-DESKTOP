package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;

/* JADX INFO: loaded from: classes7.dex */
public class SetMotionSensorEnableRequest extends Request {
    private Integer enable;

    public Integer getEnable() {
        return this.enable;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.setMotionSensorEnable;
    }

    public void setEnable(Integer num) {
        this.enable = num;
    }
}
