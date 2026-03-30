package com.tplinkra.iot.devices.smartplug.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;

/* JADX INFO: loaded from: classes7.dex */
public class GetLightSensorConfigRequest extends Request {
    private Integer hwId;

    public Integer getHwId() {
        return this.hwId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartPlug.getLightSensorConfig;
    }

    public void setHwId(Integer num) {
        this.hwId = num;
    }
}
