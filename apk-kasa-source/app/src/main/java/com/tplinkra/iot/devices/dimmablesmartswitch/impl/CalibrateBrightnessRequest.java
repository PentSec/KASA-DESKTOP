package com.tplinkra.iot.devices.dimmablesmartswitch.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;

/* JADX INFO: loaded from: classes7.dex */
public class CalibrateBrightnessRequest extends Request {
    private Integer maxThreshold;
    private Integer minThreshold;

    public Integer getMaxThreshold() {
        return this.maxThreshold;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractDimmableSmartSwitch.calibrateBrightness;
    }

    public Integer getMinThreshold() {
        return this.minThreshold;
    }

    public void setMaxThreshold(Integer num) {
        this.maxThreshold = num;
    }

    public void setMinThreshold(Integer num) {
        this.minThreshold = num;
    }
}
