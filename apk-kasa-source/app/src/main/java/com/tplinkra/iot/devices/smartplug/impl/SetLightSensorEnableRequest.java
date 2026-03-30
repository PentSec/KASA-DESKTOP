package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;

/* JADX INFO: loaded from: classes7.dex */
public class SetLightSensorEnableRequest extends Request {
    private Integer enable;
    private Integer hwId;

    public Integer getEnable() {
        return this.enable;
    }

    public Integer getHwId() {
        return this.hwId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.setLightSensorEnable;
    }

    public void setEnable(Integer num) {
        this.enable = num;
    }

    public void setHwId(Integer num) {
        this.hwId = num;
    }
}
